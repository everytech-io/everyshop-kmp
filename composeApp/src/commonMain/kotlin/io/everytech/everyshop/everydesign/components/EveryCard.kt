package io.everytech.everyshop.everydesign.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.everytech.everyshop.everydesign.theme.EverySpacing

/**
 * EveryDesign card component.
 *
 * Simplified card for content grouping.
 *
 * @param modifier Optional modifier
 * @param onClick Optional click handler
 * @param elevation Card elevation level
 * @param content Card content
 *
 * Example:
 * ```kotlin
 * EveryCard(onClick = { /* handle click */ }) {
 *     EveryText("Card content")
 * }
 * ```
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EveryCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    elevation: EveryCardElevation = EveryCardElevation.Medium,
    content: @Composable ColumnScope.() -> Unit
) {
    val elevationDp = when (elevation) {
        EveryCardElevation.None -> 0.dp
        EveryCardElevation.Low -> 1.dp
        EveryCardElevation.Medium -> 2.dp
        EveryCardElevation.High -> 4.dp
    }
    
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier,
            elevation = CardDefaults.cardElevation(defaultElevation = elevationDp),
            content = content
        )
    } else {
        Card(
            modifier = modifier,
            elevation = CardDefaults.cardElevation(defaultElevation = elevationDp),
            content = content
        )
    }
}

enum class EveryCardElevation {
    None, Low, Medium, High
}
