<!--*
# Document freshness: For more information, see go/fresh-source.
freshness: { owner: 'haodong' reviewed: '2026-04-24' }
*-->

# Tonal Palettes

A `TonalPalette` is a set of colors that share the same **Hue** and **Chroma**
but differ in **Tone**. This is the fundamental building block for Material 3's
dynamic color schemes.

## Why Tonal Palettes?

In Material 3, accessibility is baked into the design by using consistent Tone
levels for specific UI roles. For example, a "Primary" color might be at Tone 40
in light mode and Tone 80 in dark mode. By using a Tonal Palette, you ensure
that these colors maintain the same aesthetic identity (Hue and Chroma) while
satisfying contrast requirements.

## Using `TonalPalette`

### Construction

```java
import com.google.ux.material.libmonet.palettes.TonalPalette;

// From an ARGB color
TonalPalette palette = TonalPalette.fromInt(0xFF4285F4);

// From specific Hue and Chroma
TonalPalette paletteHC = TonalPalette.fromHueAndChroma(210.0, 48.0);
```

### Retrieving Tones

You can retrieve any tone from 0 to 100.

```java
// Retrieves ARGB values
int darkTone = palette.tone(30);
int lightTone = palette.tone(90);
int middleTone = palette.tone(50);
```

### Key Colors

The "Key Color" of a palette is the color at Tone 50 or the tone closest to it
that can achieve the palette's requested Chroma. It represents the "vibrancy" of
the palette.

```java
int keyColor = palette.getKeyColor().toInt();
```

## Use Case: Custom Color Ramps

If you are building a custom UI component that needs a range of shades (like a
heatmap or a complex data visualization), `TonalPalette` ensures every shade is
perceptually balanced.

```java
public void drawGradient(TonalPalette palette) {
    for (int t = 0; t <= 100; t += 10) {
        int color = palette.tone(t);
        // Draw segment with 'color'
    }
}
```

## Material 3 Standard Tones

While you can use any tone, Material Design 3 typically uses these specific
steps:

-   **0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 95, 99, 100**

These steps are often used to define the tokens for a theme (e.g., Tone 10 is
often used for "On-Surface" in light mode).
