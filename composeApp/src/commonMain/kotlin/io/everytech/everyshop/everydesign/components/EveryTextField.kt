package io.everytech.everyshop.everydesign.components

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * EveryDesign text field component.
 *
 * @param value Current text value
 * @param onValueChange Callback when text changes
 * @param modifier Optional modifier
 * @param label Optional label text
 * @param placeholder Optional placeholder text
 * @param enabled Whether field is enabled
 * @param singleLine Whether to restrict to single line
 *
 * Example:
 * ```kotlin
 * EveryTextField(
 *     value = searchQuery,
 *     onValueChange = { searchQuery = it },
 *     label = "Search products",
 *     placeholder = "Enter product name..."
 * )
 * ```
 */
@Composable
fun EveryTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    enabled: Boolean = true,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label?.let { { Text(it) } },
        placeholder = placeholder?.let { { Text(it) } },
        enabled = enabled,
        singleLine = singleLine
    )
}
