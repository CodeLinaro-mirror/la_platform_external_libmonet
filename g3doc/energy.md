<!--*
# Document freshness: For more information, see go/fresh-source.
freshness: { owner: 'haodong' reviewed: '2026-04-30' }
*-->

# Energy Colors

`EnergyColors` is a specialized utility for generating vibrant accents and
gradients, often used for "active" or "energized" states in UI components (e.g.,
progress bars, selection states).

## Choosing an API

Depending on your application's context, choose the appropriate `EnergyColors`
method:

1.  **`withAccents` (Recommended)**: Use this when your app has a Material
    theme. It uses your existing primary, secondary, tertiary, and surface
    colors as "hints". This allows the algorithm to pick a rotation direction
    and amount that ensures the new energized colors feel harmonious with the
    rest of your theme.
2.  **`withHueRotations`**: Use this when you do not have a theme context. It's
    best to specify only a `direction` (clockwise vs. counter-clockwise) rather
    than exact rotation amounts. Avoiding manual hue targeting prevents creating
    "bad looks" that clash or lack sufficient contrast.

## Theme-based Accents

`withAccents` is the primary way to generate energized colors that are aware of
the surrounding theme.

```java
import com.google.ux.material.libmonet.energy.EnergyColors;
import com.google.ux.material.libmonet.hct.Hct;

// 1. The color you want to generate energized accents for.
Hct baseColor = ...;

// 2. Reference colors from your current DynamicScheme.
// These act as anchor points to guide the hue rotation.
Hct primary = ...;
Hct secondary = ...;
Hct tertiary = ...;
Hct surface = ...;

List<Hct> accents = EnergyColors.withAccents(
    baseColor, primary, secondary, tertiary, surface,
    /* isBaseline= */ false,
    // 3. Specifies the role of the baseColor to optimize the effect.
    EnergyColors.BaseColorRole.PRIMARY
);
```

### Parameters

-   **`baseColor`**: The color you want to "energize".
-   **`primary`, `secondary`, `tertiary`, `surface`**: Current theme colors.
    These provide context for color balance.
-   **`isBaseline`**: If true, uses a more constrained algorithm with smaller
    hue shifts and chroma values, resulting in a more subtle, baseline Material
    effect.
-   **`baseColorRole`**: (Optional) The semantic role of the `baseColor`. If
    omitted, the algorithm automatically infers the most appropriate role based
    on the color's chroma, tone, and hue proximity.
    -   `PRIMARY`, `SECONDARY`: Best for energizing the main branding colors of
        the theme.
    -   `TERTIARY`: Calibrated specifically for tertiary accents, often rotating
        in a complementary direction to the primary colors.
    -   `SURFACE`: **Unique behavior**. Optimized for neutral background and
        container colors. This role returns **4 colors** (primary energy
        gradient + a secondary complementary set).
    -   `OTHERS`: A generic fallback for colors that don't correspond to
        standard Material roles.

### Output Colors & Usage

The output list contains `Hct` colors designed for gradients or highlights.

-   **Standard Roles**: Returns `[energyMid, energyEnd]`.
    -   `energyMid`: A moderately vibrant version of the `baseColor`.
    -   `energyEnd`: A highly vibrant/shifted version for the end of a gradient.
-   **`SURFACE` Role**: Returns `[energyMid, energyEnd, energyComplementMid,
    energyComplementEnd]`.
    -   The `Complement` colors provide an additional set of accents that
        contrast well with both the surface and the primary energy colors.

## Manual Hue Rotations

You can also generate energy colors by specifying manual hue rotations and
directions. This is useful when theme context is unavailable. Specifying only
the `direction` is preferred so the API can use its default, balanced rotation
amounts.

```java
// Rotates the base color to find complementary energy accents
List<Hct> rotated = EnergyColors.withHueRotations(
    baseColor,
    isDark,
    /* direction= */ 1.0,  // Preferred: Specify direction (1.0 or -1.0)
    /* endHueRotation= */ 20.0,
    /* middleHueRotation= */ 10.0
);
```

## Spec Versioning

The Energy Colors algorithm supports versioning to allow for updates and
improvements while maintaining backward compatibility.

You can specify the version by passing an optional `EnergyVersion` parameter to
the generation functions.

```java
import com.google.ux.material.libmonet.energy.EnergyColors;
import com.google.ux.material.libmonet.energy.EnergyColors.EnergyVersion;

List<Hct> accents = EnergyColors.withAccents(
    baseColor, primary, secondary, tertiary, surface,
    /* isBaseline= */ false,
    EnergyColors.BaseColorRole.PRIMARY,
    EnergyVersion.V1_0_0 // Opt-in to version 1.0.0
);
```

### Available Versions

-   `V0_9_0` (Default): The original algorithm.
-   `V1_0_0`: Refined implementation.

## Use Case: Energized Progress Bar

For a progress bar that feels dynamic, you might use the `energyMid` and
`energyEnd` from `EnergyColors` to create a linear gradient.

```java
Hct midColor = accents.get(0);
Hct endColor = accents.get(1);

LinearGradient energyGradient = new LinearGradient(
    0, 0, width, 0,
    new int[] { midColor.toInt(), endColor.toInt() },
    null, Shader.TileMode.CLAMP
);
paint.setShader(energyGradient);
```
