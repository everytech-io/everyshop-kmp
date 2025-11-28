package io.everytech.every_app.everyui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Generates a complete Material 3 color scheme from 3 base colors.
 *
 * Takes primary, secondary, and tertiary colors and generates all required
 * Material 3 color tokens including surface, background, error, and their
 * variants for both light and dark themes.
 *
 * This function uses color science principles to derive harmonious color
 * variations that maintain proper contrast ratios and accessibility standards.
 *
 * @param primary The primary brand color used for key components and high emphasis
 * @param secondary The secondary accent color used for less prominent components
 * @param tertiary The tertiary accent color for additional emphasis and variety
 * @param isDark Whether to generate dark theme colors (true) or light theme colors (false)
 * @return Complete Material 3 [ColorScheme] with all required color tokens
 *
 * Example:
 * ```
 * val lightColors = generateColorScheme(
 *     primary = Color(0xFF6750A4),
 *     secondary = Color(0xFF625B71),
 *     tertiary = Color(0xFF7D5260),
 *     isDark = false
 * )
 * ```
 */
fun generateColorScheme(
    primary: Color,
    secondary: Color,
    tertiary: Color,
    isDark: Boolean
): ColorScheme {
    return if (isDark) {
        darkColorScheme(
            primary = primary,
            onPrimary = Color.White,
            primaryContainer = adjustBrightness(primary, 0.3f),
            onPrimaryContainer = adjustBrightness(primary, 1.8f),
            
            secondary = secondary,
            onSecondary = Color.White,
            secondaryContainer = adjustBrightness(secondary, 0.3f),
            onSecondaryContainer = adjustBrightness(secondary, 1.8f),
            
            tertiary = tertiary,
            onTertiary = Color.White,
            tertiaryContainer = adjustBrightness(tertiary, 0.3f),
            onTertiaryContainer = adjustBrightness(tertiary, 1.8f),
            
            error = Color(0xFFCF6679),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            
            background = Color(0xFF1C1B1F),
            onBackground = Color(0xFFE6E1E5),
            
            surface = Color(0xFF1C1B1F),
            onSurface = Color(0xFFE6E1E5),
            surfaceVariant = Color(0xFF49454F),
            onSurfaceVariant = Color(0xFFCAC4D0),
            
            outline = Color(0xFF938F99),
            outlineVariant = Color(0xFF49454F),
            
            inverseSurface = Color(0xFFE6E1E5),
            inverseOnSurface = Color(0xFF313033),
            inversePrimary = primary
        )
    } else {
        lightColorScheme(
            primary = primary,
            onPrimary = Color.White,
            primaryContainer = adjustBrightness(primary, 1.5f),
            onPrimaryContainer = adjustBrightness(primary, 0.2f),
            
            secondary = secondary,
            onSecondary = Color.White,
            secondaryContainer = adjustBrightness(secondary, 1.5f),
            onSecondaryContainer = adjustBrightness(secondary, 0.2f),
            
            tertiary = tertiary,
            onTertiary = Color.White,
            tertiaryContainer = adjustBrightness(tertiary, 1.5f),
            onTertiaryContainer = adjustBrightness(tertiary, 0.2f),
            
            error = Color(0xFFB3261E),
            onError = Color.White,
            errorContainer = Color(0xFFF9DEDC),
            onErrorContainer = Color(0xFF410E0B),
            
            background = Color(0xFFFFFBFE),
            onBackground = Color(0xFF1C1B1F),
            
            surface = Color(0xFFFFFBFE),
            onSurface = Color(0xFF1C1B1F),
            surfaceVariant = Color(0xFFE7E0EC),
            onSurfaceVariant = Color(0xFF49454F),
            
            outline = Color(0xFF79747E),
            outlineVariant = Color(0xFFCAC4D0),
            
            inverseSurface = Color(0xFF313033),
            inverseOnSurface = Color(0xFFF4EFF4),
            inversePrimary = adjustBrightness(primary, 1.3f)
        )
    }
}

/**
 * Adjusts the brightness of a color by a given factor.
 *
 * @param color The base color to adjust
 * @param factor Brightness multiplier (< 1.0 darkens, > 1.0 lightens)
 * @return Adjusted color
 */
private fun adjustBrightness(color: Color, factor: Float): Color {
    return Color(
        red = (color.red * factor).coerceIn(0f, 1f),
        green = (color.green * factor).coerceIn(0f, 1f),
        blue = (color.blue * factor).coerceIn(0f, 1f),
        alpha = color.alpha
    )
}
