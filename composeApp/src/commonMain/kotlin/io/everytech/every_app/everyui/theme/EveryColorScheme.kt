package io.everytech.every_app.everyui.theme

import androidx.compose.material3.ColorScheme

/**
 * Wrapper for Material 3 ColorScheme to provide full customization option.
 *
 * This class allows advanced users to provide a complete Material 3 color scheme
 * when the simplified 3-color API doesn't meet their needs. Most users should use
 * the simplified [EveryUiTheme] API instead.
 *
 * @param lightScheme The complete color scheme for light theme
 * @param darkScheme The complete color scheme for dark theme
 *
 * Example:
 * ```
 * val customScheme = EveryColorScheme(
 *     lightScheme = lightColorScheme(
 *         primary = Color(0xFF6750A4),
 *         // ... all other colors
 *     ),
 *     darkScheme = darkColorScheme(
 *         primary = Color(0xFFD0BCFF),
 *         // ... all other colors
 *     )
 * )
 * ```
 *
 * @see EveryUiTheme
 */
data class EveryColorScheme(
    val lightScheme: ColorScheme,
    val darkScheme: ColorScheme
)
