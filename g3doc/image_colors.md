<!--*
# Document freshness: For more information, see go/fresh-source.
freshness: { owner: 'haodong' reviewed: '2026-04-24' }
*-->

# Extracting Colors from Images

One of the most powerful features of MCU is the ability to extract a "seed
color" from an image (like a user's wallpaper) to power a dynamic theme. This is
a two-step process: **Quantization** and **Scoring**.

## Step 1: Quantization

Quantization reduces the millions of colors in an image down to a small set of
representative clusters. MCU uses `QuantizerCelebi`, which combines a Wu
quantizer for initial state with a fast K-Means (Wsmeans) for refinement.

```java
import com.google.ux.material.libmonet.quantize.QuantizerCelebi;
import java.util.Map;

int[] pixels = getPixelsFromImage(); // Your image loading logic

// Get a map of ARGB color -> pixel count (population)
// Target 128 clusters for good representation
Map<Integer, Integer> clusters = QuantizerCelebi.quantize(pixels, 128);
```

## Step 2: Scoring

Not every dominant color is suitable for a theme. A bright neon green might be
dominant but too distracting as a primary UI background. `Score` filters and
ranks the clusters based on:

-   **Suitability**: Removes colors that are too dark, too light, or have very
    low chroma.
-   **Vibrancy**: Prefers colors with a healthy amount of chroma.
-   **Population**: Considers how much of the image the color represents.
-   **Diversity**: If multiple colors are requested, it ensures they are
    distinct in hue.

```java
import com.google.ux.material.libmonet.score.Score;
import java.util.List;

// Find the top 4 most suitable theme colors
List<Integer> rankedSeeds = Score.score(clusters, 4);

// The first one is usually your "Primary" seed
int primarySeed = rankedSeeds.get(0);
```

## Complete Workflow

Here is how you go from an image to a Material 3 scheme:

```java
public DynamicScheme getSchemeFromImage(int[] pixels, boolean isDark) {
    // 1. Quantize
    Map<Integer, Integer> clusters = QuantizerCelebi.quantize(pixels, 128);

    // 2. Score
    List<Integer> rankedSeeds = Score.score(clusters, 1);
    int seedArgb = rankedSeeds.get(0);

    // 3. Convert to HCT
    Hct seedHct = Hct.fromInt(seedArgb);

    // 4. Create Scheme
    return new SchemeTonalSpot(seedHct, isDark, 0.0);
}
```

## Performance Tips

-   **Resize Images**: Quantization performance depends on pixel count. Resizing
    your image to ~128x128 pixels before processing is usually sufficient for
    high-quality color extraction and significantly faster.
-   **Background Thread**: Color extraction is CPU-intensive; always run it on a
    background thread.
