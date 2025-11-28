package io.everytech.every_app.everyui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.everytech.every_app.everyui.config.EveryButtonConfig
import io.everytech.every_app.everyui.config.EveryButtonStyle
import io.everytech.every_app.everyui.theme.EveryUiTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

/**
 * EveryUI button component with opinionated styling.
 *
 * A simplified button component that wraps Material 3 Button with sensible
 * defaults and minimal configuration options. Supports three visual styles:
 * filled (default), outlined, and text.
 *
 * The button automatically adapts to the current theme and provides proper
 * touch targets, accessibility support, and visual feedback.
 *
 * @param text The button text to display
 * @param onClick Callback invoked when the button is clicked
 * @param modifier Optional modifier for the button
 * @param config Optional configuration for advanced customization
 *
 * Example (Simple):
 * ```
 * EveryButton(
 *     text = "Click Me",
 *     onClick = { /* handle click */ }
 * )
 * ```
 *
 * Example (Styled):
 * ```
 * EveryButton(
 *     text = "Submit",
 *     onClick = { /* handle click */ },
 *     config = EveryButtonConfig(
 *         style = EveryButtonStyle.Outlined,
 *         enabled = true
 *     )
 * )
 * ```
 *
 * @see EveryButtonConfig
 * @see EveryButtonStyle
 */
@Composable
fun EveryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    config: EveryButtonConfig = EveryButtonConfig.Default
) {
    when (config.style) {
        EveryButtonStyle.Filled -> {
            Button(
                onClick = onClick,
                modifier = modifier,
                enabled = config.enabled
            ) {
                Text(text)
            }
        }
        EveryButtonStyle.Outlined -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier,
                enabled = config.enabled
            ) {
                Text(text)
            }
        }
        EveryButtonStyle.Text -> {
            TextButton(
                onClick = onClick,
                modifier = modifier,
                enabled = config.enabled
            ) {
                Text(text)
            }
        }
    }
}

/**
 * Immersive preview showing all EveryButton styles in light theme.
 */
@Preview
@Composable
private fun EveryButtonPreview() {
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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EveryButton(
                text = "Filled Button",
                onClick = {},
                config = EveryButtonConfig(style = EveryButtonStyle.Filled)
            )
            
            EveryButton(
                text = "Outlined Button",
                onClick = {},
                config = EveryButtonConfig(style = EveryButtonStyle.Outlined)
            )
            
            EveryButton(
                text = "Text Button",
                onClick = {},
                config = EveryButtonConfig(style = EveryButtonStyle.Text)
            )
            
            EveryButton(
                text = "Disabled Button",
                onClick = {},
                config = EveryButtonConfig(enabled = false)
            )
        }
    }
}

/**
 * Immersive preview showing all EveryButton styles in dark theme.
 */
@Preview
@Composable
private fun EveryButtonDarkPreview() {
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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EveryButton(
                text = "Filled Button",
                onClick = {},
                config = EveryButtonConfig(style = EveryButtonStyle.Filled)
            )
            
            EveryButton(
                text = "Outlined Button",
                onClick = {},
                config = EveryButtonConfig(style = EveryButtonStyle.Outlined)
            )
            
            EveryButton(
                text = "Text Button",
                onClick = {},
                config = EveryButtonConfig(style = EveryButtonStyle.Text)
            )
            
            EveryButton(
                text = "Disabled Button",
                onClick = {},
                config = EveryButtonConfig(enabled = false)
            )
        }
    }
}
