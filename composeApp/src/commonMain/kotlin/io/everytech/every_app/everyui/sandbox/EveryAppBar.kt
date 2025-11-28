package io.everytech.every_app.everyui.sandbox

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * App bar for mini-apps within EveryAppSandbox.
 *
 * Provides a consistent app bar with:
 * - Back/Close button on the left (controlled by mini-app navigation state)
 * - Title in the center
 * - Host menu [⋯] on the right (always visible, host-controlled)
 *
 * @param title The title to display
 * @param canGoBack Whether the mini-app can go back (has screens in stack)
 * @param onBack Callback when back button is pressed
 * @param onClose Callback when close is pressed (exit mini-app)
 * @param onReload Callback when reload is pressed
 * @param onAbout Callback when about is pressed
 * @param modifier Optional modifier
 *
 * Example:
 * ```
 * EveryAppBar(
 *     title = "Products",
 *     canGoBack = navController.canPop,
 *     onBack = { navController.pop() },
 *     onClose = { exitMiniApp() },
 *     onReload = { reloadMiniApp() },
 *     onAbout = { showAbout() }
 * )
 * ```
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EveryAppBar(
    title: String,
    canGoBack: Boolean,
    onBack: () -> Unit,
    onClose: () -> Unit,
    onReload: () -> Unit,
    onAbout: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (canGoBack) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Go back"
                    )
                }
            } else {
                IconButton(onClick = onClose) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close mini-app"
                    )
                }
            }
        },
        actions = {
            EveryAppMenuButton(
                onClose = onClose,
                onReload = onReload,
                onAbout = onAbout
            )
        },
        modifier = modifier
    )
}
