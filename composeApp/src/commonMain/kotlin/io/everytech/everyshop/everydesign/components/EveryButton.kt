package io.everytech.everyshop.everydesign.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.everytech.everyshop.everydesign.theme.EverySpacing

/**
 * EveryDesign button component.
 *
 * Simplified button with sensible defaults.
 *
 * @param text Button text
 * @param onClick Click handler
 * @param modifier Optional modifier
 * @param style Button style (Filled, Outlined, Text)
 * @param enabled Whether button is enabled
 * @param loading Whether to show loading indicator
 *
 * Example:
 * ```kotlin
 * EveryButton(
 *     text = "Add to Cart",
 *     onClick = { /* handle click */ }
 * )
 * ```
 */
@Composable
fun EveryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: EveryButtonStyle = EveryButtonStyle.Filled,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    when (style) {
        EveryButtonStyle.Filled -> {
            Button(
                onClick = onClick,
                modifier = modifier,
                enabled = enabled && !loading,
                contentPadding = PaddingValues(
                    horizontal = EverySpacing.medium,
                    vertical = EverySpacing.small
                )
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text(text)
                }
            }
        }
        EveryButtonStyle.Outlined -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier,
                enabled = enabled && !loading
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier,
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Text(text)
                }
            }
        }
        EveryButtonStyle.Text -> {
            TextButton(
                onClick = onClick,
                modifier = modifier,
                enabled = enabled && !loading
            ) {
                Text(text)
            }
        }
    }
}

enum class EveryButtonStyle {
    Filled, Outlined, Text
}
