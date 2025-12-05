package io.everytech.everyshop.everydesign.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow

/**
 * EveryDesign text component with typography presets.
 *
 * @param text Text content
 * @param modifier Optional modifier
 * @param style Typography style
 * @param color Optional color override
 * @param maxLines Maximum lines before ellipsis
 *
 * Example:
 * ```kotlin
 * EveryText(
 *     text = "Product Title",
 *     style = EveryTextStyle.TitleLarge
 * )
 * ```
 */
@Composable
fun EveryText(
    text: String,
    modifier: Modifier = Modifier,
    style: EveryTextStyle = EveryTextStyle.BodyMedium,
    color: Color? = null,
    maxLines: Int = Int.MAX_VALUE
) {
    val textStyle = when (style) {
        EveryTextStyle.DisplayLarge -> MaterialTheme.typography.displayLarge
        EveryTextStyle.DisplayMedium -> MaterialTheme.typography.displayMedium
        EveryTextStyle.DisplaySmall -> MaterialTheme.typography.displaySmall
        EveryTextStyle.HeadlineLarge -> MaterialTheme.typography.headlineLarge
        EveryTextStyle.HeadlineMedium -> MaterialTheme.typography.headlineMedium
        EveryTextStyle.HeadlineSmall -> MaterialTheme.typography.headlineSmall
        EveryTextStyle.TitleLarge -> MaterialTheme.typography.titleLarge
        EveryTextStyle.TitleMedium -> MaterialTheme.typography.titleMedium
        EveryTextStyle.TitleSmall -> MaterialTheme.typography.titleSmall
        EveryTextStyle.BodyLarge -> MaterialTheme.typography.bodyLarge
        EveryTextStyle.BodyMedium -> MaterialTheme.typography.bodyMedium
        EveryTextStyle.BodySmall -> MaterialTheme.typography.bodySmall
        EveryTextStyle.LabelLarge -> MaterialTheme.typography.labelLarge
        EveryTextStyle.LabelMedium -> MaterialTheme.typography.labelMedium
        EveryTextStyle.LabelSmall -> MaterialTheme.typography.labelSmall
    }
    
    Text(
        text = text,
        modifier = modifier,
        style = textStyle,
        color = color ?: Color.Unspecified,
        maxLines = maxLines,
        overflow = if (maxLines != Int.MAX_VALUE) TextOverflow.Ellipsis else TextOverflow.Clip
    )
}

enum class EveryTextStyle {
    DisplayLarge, DisplayMedium, DisplaySmall,
    HeadlineLarge, HeadlineMedium, HeadlineSmall,
    TitleLarge, TitleMedium, TitleSmall,
    BodyLarge, BodyMedium, BodySmall,
    LabelLarge, LabelMedium, LabelSmall
}
