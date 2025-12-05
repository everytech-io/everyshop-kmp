package io.everytech.everyshop.everydesign.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.compose.SubcomposeAsyncImage

/**
 * EveryDesign image component with loading states.
 *
 * Uses Coil for efficient image loading with caching.
 *
 * @param url Image URL
 * @param contentDescription Accessibility description
 * @param modifier Optional modifier
 * @param contentScale How to scale the image
 *
 * Example:
 * ```kotlin
 * EveryImage(
 *     url = product.imageUrl,
 *     contentDescription = product.title,
 *     contentScale = ContentScale.Crop
 * )
 * ```
 */
@Composable
fun EveryImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    SubcomposeAsyncImage(
        model = url,
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = contentScale,
        loading = {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    )
}
