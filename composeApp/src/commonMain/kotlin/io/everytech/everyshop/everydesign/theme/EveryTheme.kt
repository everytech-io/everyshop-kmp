package io.everytech.everyshop.everydesign.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/**
 * EveryDesign theme wrapper.
 * 
 * Provides Material 3 theming with brand customization from BrandConfig.
 *
 * @param darkTheme Whether to use dark theme (defaults to system preference)
 * @param content Composable content to be themed
 *
 * Example:
 * ```kotlin
 * EveryTheme {
 *     // Your app content
 * }
 * ```
 */
@Composable
fun EveryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        EveryDarkColorScheme
    } else {
        EveryLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = EveryTypography,
        content = content
    )
}
