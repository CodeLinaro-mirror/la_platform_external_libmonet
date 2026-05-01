<!--*
# Document freshness: For more information, see go/fresh-source.
freshness: { owner: 'haodong' reviewed: '2026-04-24' }
*-->

# Material Color Utilities (MCU) - Java

Material Color Utilities (MCU) is a cross-platform collection of libraries for
color, including HCT (a color system that provides perceptually accurate color
measurement), quantization, and scoring. It powers the Material 3 dynamic color
system.

> [!IMPORTANT] **Android Developers**: Dynamic colors are already available on
> the Android framework through **System UI (SysUI)**. You should only use this
> library as a direct dependency if the framework's dynamic colors are not
> available or suitable for your specific use case. For standard implementation,
> refer to the
> [Android Dynamic Color developer guide](https://developer.android.com/develop/ui/views/theming/dynamic-colors)
> (or [go/usingmonet](http://go/usingmonet) for internal system apps).

This documentation provides a deep dive into the Java implementation of MCU.

## Documentation Guides

-   **[HCT Color Space](hct.md)**: Understand the Hue, Chroma, and Tone system
    and why it's used for accessible design.
-   **[Tonal Palettes](palettes.md)**: Learn how to create color ramps that
    maintain consistent aesthetic qualities across different luminance levels.
-   **[Dynamic Color Schemes](dynamic_color.md)**: Generate full Material 3
    color themes (Primary, Secondary, Surface, etc.) that adapt to user
    preferences and accessibility requirements.
-   **[Extracting Colors from Images](image_colors.md)**: Implement the "seed
    color" extraction pipeline used for wallpaper-based theming.
-   **[A11y & Design Utilities](utilities.md)**: Contrast measurement, color
    harmonization (Blending), and color temperature utilities
    (Analogous/Complementary).
-   **[Energy Colors](energy.md)**: Specialized utilities for generating vibrant
    gradients and "energized" UI states.

## Quick Start

The most common use case is generating a scheme from a single color:

```java
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.scheme.SchemeTonalSpot;

// 1. Define a source color
Hct sourceColor = Hct.fromInt(0xFF4285F4);

// 2. Specify environment (Dark mode, Contrast level)
boolean isDark = false;
double contrastLevel = 0.0; // 0.0 = Standard, 0.5 = Medium, 1.0 = High

// 3. Generate a scheme
SchemeTonalSpot scheme = new SchemeTonalSpot(sourceColor, isDark, contrastLevel);

// 4. Use the colors
int primary = scheme.getPrimary();
int background = scheme.getBackground();
```

For more details on how schemes work and the available variants, see the
[Dynamic Color guide](dynamic_color.md).
