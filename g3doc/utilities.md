<!--*
# Document freshness: For more information, see go/fresh-source.
freshness: { owner: 'haodong' reviewed: '2026-04-24' }
*-->

# A11y & Design Utilities

MCU provides several atomic utilities for common design tasks and accessibility
checks.

## Contrast

The `Contrast` class provides methods to measure the legibility of two colors
using the WCAG standard (Contrast Ratio).

### Measuring Ratio

```java
import com.google.ux.material.libmonet.contrast.Contrast;

// Compare two tones (0-100)
double ratio = Contrast.ratioOfTones(40.0, 100.0);
System.out.println("Ratio: " + ratio + ":1");
```

### Finding contrasting colors

A common use case is finding a color that meets a specific contrast requirement
(e.g., 4.5:1) against a background.

```java
double backgroundTone = 30.0;
double requiredRatio = 4.5;

// Find a tone that is lighter than the background and meets the ratio
double targetTone = Contrast.lighter(backgroundTone, requiredRatio);

if (targetTone != -1) {
    int foregroundColor = TonalPalette.fromInt(0xFFFFFFFF).tone((int)targetTone);
}
```

## Blending (Harmonization)

`Blend` allows you to shift a "design color" towards a "source color" so that
they look aesthetically pleasing together. This is useful for brand icons that
need to coexist with a dynamic theme.

```java
import com.google.ux.material.libmonet.blend.Blend;

int brandIconColor = 0xFFEF5350; // A red icon
int userThemeColor = 0xFF4285F4; // A blue theme seed

// Shifting the red towards the blue slightly so it is "harmonized"
int harmonizedColor = Blend.harmonize(brandIconColor, userThemeColor);
```

### Blending Modes

-   `harmonize`: Hue-only shift (keeps identity).
-   `hctHue`: Blends hue in HCT space.
-   `cam16Ucs`: Blends color in a standard uniform color space (affects hue,
    chroma, and tone).

## Temperature (Analogous & Complementary)

The `TemperatureCache` helps find colors that relate via temperature theory
(Warm vs. Cool).

```java
import com.google.ux.material.libmonet.temperature.TemperatureCache;
import com.google.ux.material.libmonet.hct.Hct;

TemperatureCache cache = new TemperatureCache(Hct.fromInt(0xFF4285F4));

// Find the complementary color (across the color wheel)
Hct complement = cache.getComplement();

// Find 5 analogous colors (nearby on the color wheel)
List<Hct> analogous = cache.getAnalogousColors();
```

Use Case: Use **analogous colors** for non-semantic groupings in data charts
(e.g., categories that are similar). Use **complementary colors** to call
attention to a specific data point.
