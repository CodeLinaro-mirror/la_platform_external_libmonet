<!--*
# Document freshness: For more information, see go/fresh-source.
freshness: { owner: 'haodong' reviewed: '2026-04-24' }
*-->

# HCT Color Space

HCT (Hue, Chroma, Tone) is a color system designed for use in design systems. It
is based on CAM16, a color appearance model, but uses L\* from the L\*a\*b\*
color space for its "Tone" component. L\*a\*b\* is an industry-standard color
space where L\* represents perceptual lightness, a\* represents the color's
position between red and green, and b\* represents its position between yellow
and blue. Using L\* as Tone ensures HCT has a direct link to perceptual
lightness and accessibility standards.

## Why HCT?

Standard color spaces like **RGB** and **HSL** are not perceptually accurate.
For example, pure Yellow and pure Blue might have the same "Lightness" in HSL
(50%), but to the human eye, Yellow is significantly brighter.

HCT solves this by using **Tone**, which corresponds directly to how humans
perceive brightness.

-   A difference of 50 in Tone guarantees a contrast ratio of at least 4.5:1
    (WCAG AA).
-   A difference of 40 in Tone guarantees 3.0:1 (WCAG Large Text).

## Components

-   **Hue (0-360)**: The "color" itself (Red, Green, Blue, etc.).
-   **Chroma (0-130+)**: The "intensity" or "colorfulness". Note that there's a
    physical limit to chroma for any given Hue/Tone pair (the "gamut").
-   **Tone (0-100)**: Perceptual luminance. Tone 0 is absolute black, Tone 100
    is absolute white.

## Using the `Hct` Class

The `Hct` class is the primary entry point for color manipulation.

### Creation

```java
import com.google.ux.material.libmonet.hct.Hct;

// From Hue, Chroma, Tone
Hct color = Hct.from(210.0, 48.0, 60.0);

// From ARGB
Hct fromArgb = Hct.fromInt(0xFF0000FF);
```

### Manipulation

You can change individual components. Note that changing one component might
affect others if the resulting color falls outside the displayable gamut (e.g.,
setting a very high Chroma at Tone 99 might forcedly decrease Chroma).

```java
Hct color = Hct.from(120.0, 40.0, 50.0);

color.setHue(200.0);
color.setTone(80.0);

System.out.println("New ARGB: " + Integer.toHexString(color.toInt()));
```

## Advanced: Color Relativity & Viewing Conditions

Colors look different depending on their surroundings (e.g., the same gray looks
lighter on a black background than on a white one). HCT can account for this
using `ViewingConditions`.

```java
import com.google.ux.material.libmonet.hct.ViewingConditions;

// Default conditions (standard lighting)
Hct standard = Hct.fromInt(0xFF4285F4);

// Translate color to different viewing conditions
ViewingConditions dimConditions = ViewingConditions.make(
    /* whitePoint= */ new double[] {95.047, 100.0, 108.883},
    /* adaptingLuminance= */ 50.0,
    /* backgroundLkp= */ 50.0,
    /* surround= */ 2.0,
    /* discountingIlluminant= */ false
);

Hct interpreted = standard.inViewingConditions(dimConditions);
```

For most UI use cases, the default viewing conditions are sufficient.
