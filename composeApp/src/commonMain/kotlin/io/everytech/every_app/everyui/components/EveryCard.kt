package io.everytech.every_app.everyui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.everytech.every_app.everyui.config.EveryCardConfig
import io.everytech.every_app.everyui.config.EveryCardElevation
import io.everytech.every_app.everyui.theme.EveryUiTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

/**
 * EveryUI card component with opinionated styling.
 *
 * A simplified card component that wraps Material 3 Card with sensible
 * defaults for content grouping and elevation. Cards are used to group
 * related content and actions in a single container.
 *
 * The card automatically adapts to the current theme and provides proper
 * elevation shadows, rounded corners, and optional click handling.
 *
 * @param modifier Optional modifier for the card
 * @param onClick Optional click handler for the card. When provided, the card becomes clickable
 * @param config Optional configuration for advanced customization
 * @param content The composable content inside the card
 *
 * Example (Simple):
 * ```
 * EveryCard {
 *     EveryText("Card content")
 * }
 * ```
 *
 * Example (Clickable):
 * ```
 * EveryCard(
 *     onClick = { /* handle click */ },
 *     config = EveryCardConfig(elevation = EveryCardElevation.High)
 * ) {
 *     EveryText("Clickable card")
 * }
 * ```
 *
 * @see EveryCardConfig
 * @see EveryCardElevation
 */
@Composable
fun EveryCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    config: EveryCardConfig = EveryCardConfig.Default,
    content: @Composable ColumnScope.() -> Unit
) {
    val elevation = when (config.elevation) {
        EveryCardElevation.None -> CardDefaults.cardElevation(defaultElevation = 0.dp)
        EveryCardElevation.Low -> CardDefaults.cardElevation(defaultElevation = 2.dp)
        EveryCardElevation.Medium -> CardDefaults.cardElevation(defaultElevation = 4.dp)
        EveryCardElevation.High -> CardDefaults.cardElevation(defaultElevation = 8.dp)
    }

    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier,
            elevation = elevation
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                content = content
            )
        }
    } else {
        Card(
            modifier = modifier,
            elevation = elevation
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                content = content
            )
        }
    }
}

/**
 * Immersive preview showing all EveryCard elevation levels in light theme.
 */
@Preview
@Composable
private fun EveryCardPreview() {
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
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                config = EveryCardConfig(elevation = EveryCardElevation.None)
            ) {
                Text("No Elevation Card")
                Text("Flat appearance")
            }
            
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                config = EveryCardConfig(elevation = EveryCardElevation.Low)
            ) {
                Text("Low Elevation Card")
                Text("Subtle depth")
            }
            
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                config = EveryCardConfig(elevation = EveryCardElevation.Medium)
            ) {
                Text("Medium Elevation Card")
                Text("Standard depth (default)")
            }
            
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                config = EveryCardConfig(elevation = EveryCardElevation.High)
            ) {
                Text("High Elevation Card")
                Text("Prominent depth")
            }
            
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                onClick = { }
            ) {
                Text("Clickable Card")
                Text("Tap to interact")
            }
        }
    }
}

/**
 * Immersive preview showing all EveryCard elevation levels in dark theme.
 */
@Preview
@Composable
private fun EveryCardDarkPreview() {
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
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                config = EveryCardConfig(elevation = EveryCardElevation.None)
            ) {
                Text("No Elevation Card")
                Text("Flat appearance")
            }
            
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                config = EveryCardConfig(elevation = EveryCardElevation.Medium)
            ) {
                Text("Medium Elevation Card")
                Text("Standard depth (default)")
            }
            
            EveryCard(
                modifier = Modifier.fillMaxWidth(),
                config = EveryCardConfig(elevation = EveryCardElevation.High)
            ) {
                Text("High Elevation Card")
                Text("Prominent depth")
            }
        }
    }
}
