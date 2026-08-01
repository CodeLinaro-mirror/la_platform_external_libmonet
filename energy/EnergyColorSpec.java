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

/** Interface for Energy Color Specifications. */
interface EnergyColorSpec {
  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @param baseColorRole The role of the base color to generate.
   * @return A list containing energy colors.
   */
  List<Hct> withAccents(
      Hct baseColor,
      Hct primaryColor,
      Hct secondaryColor,
      Hct tertiaryColor,
      Hct surfaceColor,
      boolean isBaseline,
      EnergyColors.BaseColorRole baseColorRole);

  /**
   * Generates Energy Colors (or Energy Complement Colors) using Material Theme inputs.
   *
   * @param baseColor The base color of the energy gradient.
   * @param primaryColor The Primary color of the theme.
   * @param secondaryColor The Secondary color of the theme.
   * @param tertiaryColor The Tertiary color of the theme.
   * @param surfaceColor The Surface color of the theme.
   * @param isBaseline Whether the baseline shifts are used.
   * @return A list containing energy colors.
   */
  default List<Hct> withAccents(
      Hct baseColor,
      Hct primaryColor,
      Hct secondaryColor,
      Hct tertiaryColor,
      Hct surfaceColor,
      boolean isBaseline) {
    return withAccents(
        baseColor, primaryColor, secondaryColor, tertiaryColor, surfaceColor, isBaseline, null);
  }

  /**
   * Generates energy colors based on hue rotations from a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param rotationDirection The direction of hue rotation.
   * @param endHueRotation The hue rotation for the energy end color.
   * @param middleHueRotation The hue rotation for the energy middle color.
   * @return A list containing energy colors.
   */
  List<Hct> withHueRotations(
      Hct baseColor,
      boolean isDark,
      double rotationDirection,
      double endHueRotation,
      double middleHueRotation);

  /**
   * Generates energy colors based on a base color.
   *
   * @param baseColor The base color.
   * @param isDark Whether the theme is dark.
   * @param endHue The hue of the energy end color.
   * @param middleHue The hue of the energy middle color.
   * @return A list containing energy colors.
   */
  List<Hct> withHueValues(Hct baseColor, boolean isDark, double endHue, double middleHue);
}
