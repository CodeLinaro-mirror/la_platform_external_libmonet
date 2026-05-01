<!--*
# Document freshness: For more information, see go/fresh-source.
freshness: { owner: 'haodong' reviewed: '2026-04-24' }
*-->

# Dynamic Color Schemes

`DynamicScheme` is the core class for generating a set of Material 3 color roles
from a source "seed" color. It handles the logic of creating multiple
`TonalPalette` instances and deriving specific colors based on the theme
variant, light/dark mode, and contrast level.

## Variants

MCU provides several `DynamicScheme` implementations (variants) that produce
different aesthetic looks:

| Variant         | Implementation     | Description       | Use Case         |
| :-------------- | :----------------- | :---------------- | :--------------- |
| **Tonal Spot**  | `SchemeTonalSpot`  | Soft, calm colors | Default          |
:                 :                    : with limited      : general-purpose  :
:                 :                    : chroma.           : theming.         :
| **Vibrant**     | `SchemeVibrant`    | Maximizes         | High-energy,     |
:                 :                    : colorfulness for  : brand-forward    :
:                 :                    : primary and       : apps.            :
:                 :                    : secondary         :                  :
:                 :                    : accents.          :                  :
| **Expressive**  | `SchemeExpressive` | Uses hues         | Creative,        |
:                 :                    : adjacent to the   : artistic apps.   :
:                 :                    : seed for          :                  :
:                 :                    : unexpected color  :                  :
:                 :                    : pairings.         :                  :
| **Rainbow**     | `SchemeRainbow`    | A playful theme   | Playful, vibrant |
:                 :                    : where the source  : apps.            :
:                 :                    : color's hue is    :                  :
:                 :                    : spread across     :                  :
:                 :                    : palettes.         :                  :
| **Fruit Salad** | `SchemeFruitSalad` | Another playful   | Colorful, lively |
:                 :                    : theme with        : interfaces.      :
:                 :                    : high-chroma       :                  :
:                 :                    : palettes shifted  :                  :
:                 :                    : in hue.           :                  :
| **Neutral**     | `SchemeNeutral`    | Desaturates the   | Professional,    |
:                 :                    : source color for  : utilitarian      :
:                 :                    : a near-grayscale  : tools.           :
:                 :                    : look.             :                  :
| **Fidelity**    | `SchemeFidelity`   | Matches the       | When precise     |
:                 :                    : source color's    : brand color      :
:                 :                    : chroma exactly    : matching is      :
:                 :                    : where possible.   : required.        :
| **Content**     | `SchemeContent`    | Used for          | Media players,   |
:                 :                    : content-based     : gallery views.   :
:                 :                    : theming (e.g.,    :                  :
:                 :                    : coloring an album :                  :
:                 :                    : view based on     :                  :
:                 :                    : cover art).       :                  :
| **Monochrome**  | `SchemeMonochrome` | Purely grayscale  | Minimalist       |
:                 :                    : tones.            : design.          :
| **CMF**         | `SchemeCmf`        | A specialized     | Advanced,        |
:                 :                    : scheme that can   : dual-seed        :
:                 :                    : take two source   : theming.         :
:                 :                    : colors for more   :                  :
:                 :                    : control.          :                  :

## Generating a Scheme

```java
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.scheme.SchemeVibrant;

Hct seed = Hct.fromInt(0xFF8B0000);
boolean isDark = true;
double contrast = 0.5; // Medium contrast

SchemeVibrant scheme = new SchemeVibrant(seed, isDark, contrast);

// Retrieve roles
int primary = scheme.getPrimary();
int surface = scheme.getSurface();
```

### Advanced: Multiple Source Colors (CMF)

While most schemes use a single seed, `SchemeCmf` (Color, Material, Finish) is
designed for more advanced use cases where you might want a distinct tertiary
color that doesn't necessarily relate to the primary seed by standard
algorithms.

```java
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.scheme.SchemeCmf;
import java.util.Arrays;

Hct primarySeed = Hct.fromInt(0xFF4285F4);
Hct tertiarySeed = Hct.fromInt(0xFF34A853);

SchemeCmf scheme = new SchemeCmf(
    Arrays.asList(primarySeed, tertiarySeed),
    isDark,
    contrast
);
```

## The Role System (Tokens)

Material 3 defines specific roles for colors. In Java, you can access these via
the `MaterialDynamicColors` class or convenience methods on the `DynamicScheme`
class.

### Primary Roles

-   `primary`: Main brand color.
-   `onPrimary`: Contrast color for text/icons on primary.
-   `primaryContainer`: Subtle background for primary elements.
-   `onPrimaryContainer`: Text/icons on primary container.

### Surface Roles

-   `surface`: Main background for cards/sheets.
-   `onSurface`: Text/icons on surface.
-   `surfaceContainer`, `surfaceContainerLow`, `surfaceContainerHigh`: Different
    elevation levels using tonal shifts rather than shadows.

### Example: Mapping Roles to UI

```java
Button myButton = ...;
myButton.setBackgroundColor(scheme.getPrimary());
myButton.setTextColor(scheme.getOnPrimary());

Card myCard = ...;
myCard.setCardBackgroundColor(scheme.getSurfaceContainerLow());
```

## Adapting to Accessibility

`DynamicScheme` makes it easy to respect user settings:

-   **Dark Mode**: Toggle `isDark` between `true` and `false`.
-   **Contrast**: Set `contrastLevel` between `-1.0` (min) and `1.0` (max).
    -   `0.0` is standard.
    -   `0.5` typically targets Medium Contrast.
    -   `1.0` typically targets High Contrast (7.0:1 ratios).

The algorithms automatically adjust the tones across all palettes to ensure
contrast ratios are maintained even as colors shift.

## Spec Versions & Fallbacks

MCU evolves over time, with new specifications introduced to refine color logic
or add new features. In Java, this is managed via the `SpecVersion` enum.

### Available Versions

-   **`SPEC_2021` (Baseline)**: The original Material 3 specification. It
    defines the core logic for all standard variants like `TONAL_SPOT`,
    `VIBRANT`, `EXPRESSIVE`, `NEUTRAL`, `MONOCHROME`, `FIDELITY`, `CONTENT`,
    `RAINBOW`, and `FRUIT_SALAD`.
-   **`SPEC_2025` (Refinement)**: Updated algorithms for the four core variants:
    `TONAL_SPOT`, `VIBRANT`, `EXPRESSIVE`, and `NEUTRAL`. This version often
    includes refinements for better aesthetics and improved contrast handling.
-   **`SPEC_2026` (Advanced)**: Introduces the `CMF` (Color, Material, Finish)
    theme, which supports advanced dual-seed inputs for more granular control.

### Default Behavior & Fallbacks

If you don't specify a version, the library typically defaults to `SPEC_2021`
for maximum compatibility.

When a specific version is requested for a variant that didn't change in that
version, the library automatically **falls back** to the most relevant previous
version:

-   **`SPEC_2026`** + *any variant except CMF* -> falls back to **`SPEC_2025`**.
-   **`SPEC_2025`** + *most variants (except the core 4)* -> falls back to
    **`SPEC_2021`**.
-   **`CMF`** variant is unique and requires **`SPEC_2026`**; it will error if
    used with older spec versions.

This mechanism ensures that your theme generation is robust, providing the most
up-to-date logic available for your chosen aesthetic while maintaining a valid
result for older themes.
