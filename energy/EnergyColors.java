/*
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.ux.material.libmonet.energy;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.List;

/** Facade for Energy Color Generation. Delegates to versioned specifications. */
public final class EnergyColors {

  /** The role of the base color, used to determine hue strategy for Energy colors. */
  public enum BaseColorRole {
    PRIMARY,
    SECONDARY,
    TERTIARY,
    SURFACE,
    OTHERS
  }

  /** The version of the energy color spec to use. */
  public enum EnergyVersion {
    V0_9_0("0.9.0"),
    V1_0_0("1.0.0"),
    V1_1_0("1.1.0");

    private final String value;

    EnergyVersion(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }
  }

  private static final EnergyColorSpec SPEC_090 = new EnergyColorSpec090();
  private static final EnergyColorSpec SPEC_100 = new EnergyColorSpec100();
  private static final EnergyColorSpec SPEC_110 = new EnergyColorSpec110();

  private static EnergyColorSpec getSpec(EnergyVersion version) {
    if (version == EnergyVersion.V0_9_0) {
      return SPEC_090;
    }
    if (version == EnergyVersion.V1_0_0) {
      return SPEC_100;
    }
    if (version == EnergyVersion.V1_1_0) {
      return SPEC_110;
    }
    throw new UnsupportedOperationException("Version " + version + " is not implemented yet.");
  }

  // No instance fields or constructor needed for static utility class
  private EnergyColors() {}

  // --- Hct withAccents ---

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @param baseColorRole The role of the base color to generate (Primary, Secondary, Tertiary,
   *     Surface). Can be null.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static List<Hct> withAccents(
      Hct baseColor,
      Hct primaryColor,
      Hct secondaryColor,
      Hct tertiaryColor,
      Hct surfaceColor,
      boolean isBaseline,
      BaseColorRole baseColorRole) {
    return withAccents(
        baseColor,
        primaryColor,
        secondaryColor,
        tertiaryColor,
        surfaceColor,
        isBaseline,
        baseColorRole,
        EnergyVersion.V0_9_0);
  }

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @param baseColorRole The role of the base color to generate (Primary, Secondary, Tertiary,
   *     Surface). Can be null.
   * @param version The version of the energy spec to use.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static List<Hct> withAccents(
      Hct baseColor,
      Hct primaryColor,
      Hct secondaryColor,
      Hct tertiaryColor,
      Hct surfaceColor,
      boolean isBaseline,
      BaseColorRole baseColorRole,
      EnergyVersion version) {
    return getSpec(version)
        .withAccents(
            baseColor,
            primaryColor,
            secondaryColor,
            tertiaryColor,
            surfaceColor,
            isBaseline,
            baseColorRole);
  }

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static List<Hct> withAccents(
      Hct baseColor,
      Hct primaryColor,
      Hct secondaryColor,
      Hct tertiaryColor,
      Hct surfaceColor,
      boolean isBaseline) {
    return withAccents(
        baseColor,
        primaryColor,
        secondaryColor,
        tertiaryColor,
        surfaceColor,
        isBaseline,
        EnergyVersion.V0_9_0);
  }

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @param version The version of the energy spec to use.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static List<Hct> withAccents(
      Hct baseColor,
      Hct primaryColor,
      Hct secondaryColor,
      Hct tertiaryColor,
      Hct surfaceColor,
      boolean isBaseline,
      EnergyVersion version) {
    return getSpec(version)
        .withAccents(
            baseColor, primaryColor, secondaryColor, tertiaryColor, surfaceColor, isBaseline);
  }

  // --- int[] withAccents ---

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @param baseColorRole The role of the base color to generate (Primary, Secondary, Tertiary,
   *     Surface). Can be null.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static int[] withAccents(
      int baseColor,
      int primaryColor,
      int secondaryColor,
      int tertiaryColor,
      int surfaceColor,
      boolean isBaseline,
      BaseColorRole baseColorRole) {
    return withAccents(
        baseColor,
        primaryColor,
        secondaryColor,
        tertiaryColor,
        surfaceColor,
        isBaseline,
        baseColorRole,
        EnergyVersion.V0_9_0);
  }

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @param baseColorRole The role of the base color to generate (Primary, Secondary, Tertiary,
   *     Surface). Can be null.
   * @param version The version of the energy spec to use.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static int[] withAccents(
      int baseColor,
      int primaryColor,
      int secondaryColor,
      int tertiaryColor,
      int surfaceColor,
      boolean isBaseline,
      BaseColorRole baseColorRole,
      EnergyVersion version) {
    List<Hct> hcts =
        withAccents(
            Hct.fromInt(baseColor),
            Hct.fromInt(primaryColor),
            Hct.fromInt(secondaryColor),
            Hct.fromInt(tertiaryColor),
            Hct.fromInt(surfaceColor),
            isBaseline,
            baseColorRole,
            version);
    return hcts.stream().mapToInt(Hct::toInt).toArray();
  }

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static int[] withAccents(
      int baseColor,
      int primaryColor,
      int secondaryColor,
      int tertiaryColor,
      int surfaceColor,
      boolean isBaseline) {
    return withAccents(
        baseColor,
        primaryColor,
        secondaryColor,
        tertiaryColor,
        surfaceColor,
        isBaseline,
        EnergyVersion.V0_9_0);
  }

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @param version The version of the energy spec to use.
   * @return A list containing [energyMid, energyEnd] energy colors. If `baseColorRole` is
   *     `SURFACE`, the list also includes two additional complement colors: [energyMid, energyEnd,
   *     energyComplementMid, energyComplementEnd].
   */
  public static int[] withAccents(
      int baseColor,
      int primaryColor,
      int secondaryColor,
      int tertiaryColor,
      int surfaceColor,
      boolean isBaseline,
      EnergyVersion version) {
    List<Hct> hcts =
        withAccents(
            Hct.fromInt(baseColor),
            Hct.fromInt(primaryColor),
            Hct.fromInt(secondaryColor),
            Hct.fromInt(tertiaryColor),
            Hct.fromInt(surfaceColor),
            isBaseline,
            version);
    return hcts.stream().mapToInt(Hct::toInt).toArray();
  }

  // --- Hct withHueRotations ---

  /**
   * Generates energy colors based on hue rotations from a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param rotationDirection The direction of hue rotation, 1 for clockwise, -1 for
   *     counter-clockwise.
   * @param endHueRotation The hue rotation for the energy end color.
   * @param middleHueRotation The hue rotation for the energy middle color.
   * @return A list containing [energyMid, energyEnd] energy colors.
   */
  public static List<Hct> withHueRotations(
      Hct baseColor,
      boolean isDark,
      double rotationDirection,
      double endHueRotation,
      double middleHueRotation) {
    return withHueRotations(
        baseColor,
        isDark,
        rotationDirection,
        endHueRotation,
        middleHueRotation,
        EnergyVersion.V0_9_0);
  }

  /**
   * Generates energy colors based on hue rotations from a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param rotationDirection The direction of hue rotation, 1 for clockwise, -1 for
   *     counter-clockwise.
   * @param endHueRotation The hue rotation for the energy end color.
   * @param middleHueRotation The hue rotation for the energy middle color.
   * @param version The version of the energy spec to use.
   * @return A list containing [energyMid, energyEnd] energy colors.
   */
  public static List<Hct> withHueRotations(
      Hct baseColor,
      boolean isDark,
      double rotationDirection,
      double endHueRotation,
      double middleHueRotation,
      EnergyVersion version) {
    return getSpec(version)
        .withHueRotations(baseColor, isDark, rotationDirection, endHueRotation, middleHueRotation);
  }

  // --- int[] withHueRotations ---

  /**
   * Generates energy colors based on hue rotations from a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param rotationDirection The direction of hue rotation, 1 for clockwise, -1 for
   *     counter-clockwise.
   * @param endHueRotation The hue rotation for the energy end color.
   * @param middleHueRotation The hue rotation for the energy middle color.
   * @return An int array containing [energyMid, energyEnd] energy colors.
   */
  public static int[] withHueRotations(
      int baseColor,
      boolean isDark,
      double rotationDirection,
      double endHueRotation,
      double middleHueRotation) {
    return withHueRotations(
        baseColor,
        isDark,
        rotationDirection,
        endHueRotation,
        middleHueRotation,
        EnergyVersion.V0_9_0);
  }

  /**
   * Generates energy colors based on hue rotations from a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param rotationDirection The direction of hue rotation, 1 for clockwise, -1 for
   *     counter-clockwise.
   * @param endHueRotation The hue rotation for the energy end color.
   * @param middleHueRotation The hue rotation for the energy middle color.
   * @param version The version of the energy spec to use.
   * @return An int array containing [energyMid, energyEnd] energy colors.
   */
  public static int[] withHueRotations(
      int baseColor,
      boolean isDark,
      double rotationDirection,
      double endHueRotation,
      double middleHueRotation,
      EnergyVersion version) {
    List<Hct> hcts =
        withHueRotations(
            Hct.fromInt(baseColor),
            isDark,
            rotationDirection,
            endHueRotation,
            middleHueRotation,
            version);
    return new int[] {hcts.get(0).toInt(), hcts.get(1).toInt()};
  }

  // --- Hct withHueValues ---

  /**
   * Generates energy colors based on a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param endHue The hue of the energy end color.
   * @param middleHue The hue of the energy middle color.
   * @return A list containing [energyMid, energyEnd] energy colors.
   */
  public static List<Hct> withHueValues(
      Hct baseColor, boolean isDark, double endHue, double middleHue) {
    return withHueValues(baseColor, isDark, endHue, middleHue, EnergyVersion.V0_9_0);
  }

  /**
   * Generates energy colors based on a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param endHue The hue of the energy end color.
   * @param middleHue The hue of the energy middle color.
   * @param version The version of the energy spec to use.
   * @return A list containing [energyMid, energyEnd] energy colors.
   */
  public static List<Hct> withHueValues(
      Hct baseColor, boolean isDark, double endHue, double middleHue, EnergyVersion version) {
    return getSpec(version).withHueValues(baseColor, isDark, endHue, middleHue);
  }

  // --- int[] withHueValues ---

  /**
   * Generates energy colors based on a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param endHue The hue of the energy end color.
   * @param middleHue The hue of the energy middle color.
   * @return An int array containing [energyMid, energyEnd] energy colors.
   */
  public static int[] withHueValues(
      int baseColor, boolean isDark, double endHue, double middleHue) {
    return withHueValues(baseColor, isDark, endHue, middleHue, EnergyVersion.V0_9_0);
  }

  /**
   * Generates energy colors based on a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param endHue The hue of the energy end color.
   * @param middleHue The hue of the energy middle color.
   * @param version The version of the energy spec to use.
   * @return An int array containing [energyMid, energyEnd] energy colors.
   */
  public static int[] withHueValues(
      int baseColor, boolean isDark, double endHue, double middleHue, EnergyVersion version) {
    List<Hct> hcts = withHueValues(Hct.fromInt(baseColor), isDark, endHue, middleHue, version);
    return new int[] {hcts.get(0).toInt(), hcts.get(1).toInt()};
  }
}
