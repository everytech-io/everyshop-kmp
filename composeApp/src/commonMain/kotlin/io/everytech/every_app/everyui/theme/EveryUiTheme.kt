package io.everytech.every_app.everyui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * EveryUI theme wrapper that simplifies Material 3 theming.
 *
 * Provides a simplified theming API with just 3 color inputs that automatically
 * generates a complete Material 3 color scheme. This makes it easy for AI assistants
 * and developers to quickly theme apps without understanding all Material 3 color tokens.
 *
 * The theme automatically generates harmonious color variations for all Material 3
 * components including surfaces, backgrounds, containers, and their on-colors while
 * maintaining proper contrast ratios and accessibility standards.
 *
 * Advanced users can provide a full [EveryColorScheme] for complete customization
 * when the simplified API doesn't meet their needs.
 *
 * @param primaryColor The main brand color used for primary UI elements like buttons and app bars
 * @param secondaryColor The accent color used for secondary UI elements like FABs and selection controls
 * @param tertiaryColor The tertiary accent color for additional emphasis and visual variety
 * @param darkTheme Whether to use dark theme. Defaults to system preference
 * @param customColorScheme Optional full color scheme for advanced customization. When provided,
 *                          the primaryColor, secondaryColor, and tertiaryColor parameters are ignored
 * @param content The composable content to be themed
 *
 * Example (Simple):
 * ```
 * EveryUiTheme(
 *     primaryColor = Color(0xFF6750A4),
 *     secondaryColor = Color(0xFF625B71),
 *     tertiaryColor = Color(0xFF7D5260)
 * ) {
 *     // Your app content
 *     EveryButton(text = "Click Me", onClick = {})
 * }
 * ```
 *
 * Example (Advanced):
 * ```
 * EveryUiTheme(
 *     primaryColor = Color(0xFF6750A4),
 *     secondaryColor = Color(0xFF625B71),
 *     tertiaryColor = Color(0xFF7D5260),
 *     customColorScheme = EveryColorScheme(
 *         lightScheme = myCustomLightScheme,
 *         darkScheme = myCustomDarkScheme
 *     )
 * ) {
 *     // Your app content
 * }
 * ```
 *
 * @see generateColorScheme
 * @see EveryColorScheme
 */
@Composable
fun EveryUiTheme(
    primaryColor: Color,
    secondaryColor: Color,
    tertiaryColor: Color,
    darkTheme: Boolean = isSystemInDarkTheme(),
    customColorScheme: EveryColorScheme? = null,
    content: @Composable () -> Unit
) {
    val colorScheme = customColorScheme?.let {
        if (darkTheme) it.darkScheme else it.lightScheme
    } ?: generateColorScheme(
        primary = primaryColor,
        secondary = secondaryColor,
        tertiary = tertiaryColor,
        isDark = darkTheme
    )

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
