package io.everytech.every_app.everyui.sandbox

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import io.everytech.every_app.data.models.EverySpecFab
import io.everytech.every_app.everyui.theme.EveryUiTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

/**
 * Sandbox container for mini-apps within the EveryApp platform.
 *
 * EveryAppSandbox provides an isolated environment for mini-apps with:
 * - Its own navigation stack managed by [EveryNavController]
 * - Host-controlled app bar with back/close and menu [⋯]
 * - Smart back handling (pop within app, exit at root)
 * - SDUI content rendering area
 *
 * The sandbox ensures users can always exit mini-apps via the host menu,
 * regardless of the mini-app's internal state.
 *
 * @param appId Unique identifier for the mini-app
 * @param appName Display name for the mini-app
 * @param startScreen Initial screen ID to display
 * @param onExitApp Callback when user exits the mini-app (returns to host)
 * @param screenTitleProvider Function to get screen title from screen ID
 * @param content Composable content for each screen, receives nav controller and current screen
 *
 * Example:
 * ```
 * EveryAppSandbox(
 *     appId = "shopify_demo",
 *     appName = "Shopify Products",
 *     startScreen = "product_list",
 *     onExitApp = { navController.navigate("home") },
 *     screenTitleProvider = { screenId ->
 *         when (screenId) {
 *             "product_list" -> "Products"
 *             "product_detail" -> "Product Details"
 *             else -> "Unknown"
 *         }
 *     }
 * ) { navController, currentScreen ->
 *     // Render SDUI content based on currentScreen
 * }
 * ```
 *
 * @see EveryNavController
 * @see EveryAppBar
 */
@Composable
fun EveryAppSandbox(
    appId: String,
    appName: String,
    startScreen: String,
    onExitApp: () -> Unit,
    screenTitleProvider: (String) -> String = { appName },
    fabProvider: () -> EverySpecFab? = { null },
    onFabClick: (EveryNavController, EverySpecFab) -> Unit = { _, _ -> },
    content: @Composable (EveryNavController, String) -> Unit
) {
    val navController = rememberEveryNavController(
        startScreen = startScreen,
        onExitApp = onExitApp
    )
    
    var reloadKey by remember { mutableStateOf(0) }
    val fab = fabProvider()
    
    Scaffold(
        topBar = {
            EveryAppBar(
                title = screenTitleProvider(navController.currentScreen),
                canGoBack = navController.canPop,
                onBack = { navController.pop() },
                onClose = onExitApp,
                onReload = { 
                    navController.popToRoot()
                    reloadKey++
                },
                onAbout = { /* TODO: Show about dialog */ }
            )
        },
        floatingActionButton = {
            fab?.let { fabConfig ->
                FloatingActionButton(onClick = { onFabClick(navController, fabConfig) }) {
                    Icon(
                        imageVector = getFabIcon(fabConfig.icon),
                        contentDescription = fabConfig.icon
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            content(navController, navController.currentScreen)
        }
    }
}

/**
 * Maps icon name strings to Material Icons.
 */
private fun getFabIcon(iconName: String): ImageVector {
    return when (iconName.lowercase()) {
        "add" -> Icons.Default.Add
        "edit" -> Icons.Default.Edit
        "delete" -> Icons.Default.Delete
        "search" -> Icons.Default.Search
        "share" -> Icons.Default.Share
        "favorite" -> Icons.Default.Favorite
        else -> Icons.Default.Add
    }
}

/**
 * Preview showing EveryAppSandbox with sample content.
 */
@Preview
@Composable
private fun EveryAppSandboxPreview() {
    EveryUiTheme(
        primaryColor = Color(0xFF6750A4),
        secondaryColor = Color(0xFF625B71),
        tertiaryColor = Color(0xFF7D5260)
    ) {
        EveryAppSandbox(
            appId = "demo_app",
            appName = "Demo App",
            startScreen = "home",
            onExitApp = { },
            screenTitleProvider = { "Demo Screen" }
        ) { _, _ ->
            // Sample content
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                io.everytech.every_app.everyui.components.EveryText(
                    text = "This is a mini-app sandbox",
                    config = io.everytech.every_app.everyui.config.EveryTextConfig(
                        style = io.everytech.every_app.everyui.config.EveryTextStyle.Headline
                    )
                )
            }
        }
    }
}
