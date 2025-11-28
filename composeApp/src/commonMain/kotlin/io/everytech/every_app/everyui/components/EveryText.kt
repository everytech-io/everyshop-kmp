package io.everytech.every_app.everyui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import io.everytech.every_app.everyui.config.EveryTextConfig
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.everyui.theme.EveryUiTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

/**
 * EveryUI text component with opinionated typography.
 *
 * A simplified text component that wraps Material 3 Text with predefined
 * typography styles for consistency. Provides five style presets based on
 * Material 3 typography scale: Display, Headline, Title, Body, and Label.
 *
 * The text automatically adapts to the current theme and provides proper
 * contrast ratios for accessibility.
 *
 * @param text The text content to display
 * @param modifier Optional modifier for the text
 * @param config Optional configuration for advanced customization
 *
 * Example (Simple):
 * ```
 * EveryText("Hello World")
 * ```
 *
 * Example (Styled):
 * ```
 * EveryText(
 *     text = "Section Header",
 *     config = EveryTextConfig(
 *         style = EveryTextStyle.Headline,
 *         color = Color.Blue
 *     )
 * )
 * ```
 *
 * @see EveryTextConfig
 * @see EveryTextStyle
 */
@Composable
fun EveryText(
    text: String,
    modifier: Modifier = Modifier,
    config: EveryTextConfig = EveryTextConfig.Default
) {
    val textStyle = when (config.style) {
        EveryTextStyle.Display -> MaterialTheme.typography.displayMedium
        EveryTextStyle.Headline -> MaterialTheme.typography.headlineMedium
        EveryTextStyle.Title -> MaterialTheme.typography.titleMedium
        EveryTextStyle.Body -> MaterialTheme.typography.bodyMedium
        EveryTextStyle.Label -> MaterialTheme.typography.labelMedium
    }

    Text(
        text = text,
        modifier = modifier,
        style = textStyle,
        color = config.color ?: LocalTextStyle.current.color
    )
}

/**
 * Immersive preview showing all EveryText styles in light theme.
 */
@Preview
@Composable
private fun EveryTextPreview() {
    EveryUiTheme(
        primaryColor = Color(0xFF6750A4),
        secondaryColor = Color(0xFF625B71),
        tertiaryColor = Color(0xFF7D5260),
        darkTheme = false
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            EveryText(
                text = "Display Text",
                config = EveryTextConfig(style = EveryTextStyle.Display)
            )
            
            EveryText(
                text = "Headline Text",
                config = EveryTextConfig(style = EveryTextStyle.Headline)
            )
            
            EveryText(
                text = "Title Text",
                config = EveryTextConfig(style = EveryTextStyle.Title)
            )
            
            EveryText(
                text = "Body Text - This is the default style for regular content",
                config = EveryTextConfig(style = EveryTextStyle.Body)
            )
            
            EveryText(
                text = "Label Text - Small text for captions",
                config = EveryTextConfig(style = EveryTextStyle.Label)
            )
            
            EveryText(
                text = "Custom Color Text",
                config = EveryTextConfig(
                    style = EveryTextStyle.Headline,
                    color = Color(0xFF6750A4)
                )
            )
        }
    }
}

/**
 * Immersive preview showing all EveryText styles in dark theme.
 */
@Preview
@Composable
private fun EveryTextDarkPreview() {
    EveryUiTheme(
        primaryColor = Color(0xFF6750A4),
        secondaryColor = Color(0xFF625B71),
        tertiaryColor = Color(0xFF7D5260),
        darkTheme = true
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            EveryText(
                text = "Display Text",
                config = EveryTextConfig(style = EveryTextStyle.Display)
            )
            
            EveryText(
                text = "Headline Text",
                config = EveryTextConfig(style = EveryTextStyle.Headline)
            )
            
            EveryText(
                text = "Title Text",
                config = EveryTextConfig(style = EveryTextStyle.Title)
            )
            
            EveryText(
                text = "Body Text - This is the default style for regular content",
                config = EveryTextConfig(style = EveryTextStyle.Body)
            )
            
            EveryText(
                text = "Label Text - Small text for captions",
                config = EveryTextConfig(style = EveryTextStyle.Label)
            )
        }
    }
}
