package io.everytech.every_app.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import io.everytech.every_app.data.mock.MockData
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryTextConfig
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.everyui.sandbox.EveryAppSandbox
import io.everytech.every_app.sdui.SDUIRenderer

/**
 * Screen that hosts a mini-app within EveryAppSandbox.
 *
 * This screen loads a mini-app by ID and renders it using the SDUI system.
 * The EveryAppSandbox provides navigation, app bar, and host menu.
 *
 * @param appId The ID of the mini-app to load
 * @param navController The host app's navigation controller
 */
@Composable
fun MiniAppScreen(
    appId: String,
    navController: NavController
) {
    val app = MockData.apps.find { it.id == appId }
    
    if (app == null) {
        // App not found
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            EveryText(
                text = "App not found: $appId",
                config = EveryTextConfig(style = EveryTextStyle.Headline)
            )
        }
        return
    }
    
    EveryAppSandbox(
        appId = app.id,
        appName = app.name,
        startScreen = app.startScreen,
        onExitApp = {
            navController.popBackStack()
        },
        screenTitleProvider = { screenId ->
            MockData.getScreenTitle(app.id, screenId)
        }
    ) { sandboxNavController, currentScreen ->
        val screen = MockData.getScreen(app.id, currentScreen)
        
        if (screen != null) {
            SDUIRenderer.RenderScreen(
                screen = screen,
                navController = sandboxNavController
            )
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                EveryText(
                    text = "Screen not found: $currentScreen",
                    config = EveryTextConfig(style = EveryTextStyle.Body)
                )
            }
        }
    }
}
