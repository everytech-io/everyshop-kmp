package io.everytech.every_app.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import io.everytech.every_app.data.models.EverySpecFab
import io.everytech.every_app.everyspec.EverySpecRenderer
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryTextConfig
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.everyui.sandbox.EveryAppSandbox
import io.everytech.every_app.everyui.sandbox.EveryNavController
import io.everytech.every_app.ui.viewmodel.AppState
import io.everytech.every_app.ui.viewmodel.MiniAppViewModel
import io.everytech.every_app.ui.viewmodel.ScreenState

/**
 * Screen that hosts a mini-app within EveryAppSandbox.
 *
 * This screen loads a mini-app by ID and renders it using the EverySpec system.
 * The EveryAppSandbox provides navigation, app bar, and host menu.
 *
 * @param appId The ID of the mini-app to load
 * @param navController The host app's navigation controller
 */
@Composable
fun MiniAppScreen(
    appId: String,
    navController: NavController,
    viewModel: MiniAppViewModel = viewModel { MiniAppViewModel() }
) {
    val appState by viewModel.appState.collectAsState()
    val screenState by viewModel.screenState.collectAsState()
    
    LaunchedEffect(appId) {
        viewModel.loadApp(appId)
    }
    
    when (val state = appState) {
        is AppState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        
        is AppState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                EveryText(
                    text = state.message,
                    config = EveryTextConfig(style = EveryTextStyle.Headline)
                )
            }
        }
        
        is AppState.Success -> {
            val app = state.app
            
            EveryAppSandbox(
                appId = app.id,
                appName = app.name,
                startScreen = app.startScreen,
                onExitApp = {
                    navController.popBackStack()
                },
                screenTitleProvider = { screenId ->
                    when (val screenState = screenState) {
                        is ScreenState.Success -> screenState.screen.title
                        else -> app.name
                    }
                },
                fabProvider = {
                    when (val state = screenState) {
                        is ScreenState.Success -> state.screen.fab
                        else -> null
                    }
                },
                onFabClick = { sandboxNav, fab ->
                    handleFabAction(fab, sandboxNav)
                }
            ) { sandboxNavController, currentScreen ->
                LaunchedEffect(currentScreen) {
                    viewModel.loadScreen(app.id, currentScreen)
                }
                
                when (val state = screenState) {
                    is ScreenState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                    
                    is ScreenState.Error -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            EveryText(
                                text = state.message,
                                config = EveryTextConfig(style = EveryTextStyle.Body)
                            )
                        }
                    }
                    
                    is ScreenState.Success -> {
                        EverySpecRenderer.RenderScreen(
                            screen = state.screen,
                            navController = sandboxNavController
                        )
                    }
                }
            }
        }
    }
}


/**
 * Handles FAB action by executing the navigation action.
 */
private fun handleFabAction(fab: EverySpecFab, navController: EveryNavController) {
    val action = fab.action
    when (action.actionType.uppercase()) {
        "PUSH" -> {
            action.destination?.let { dest ->
                navController.push(dest, action.data.mapValues { it.value as Any })
            }
        }
        "POP" -> navController.pop()
        "REPLACE" -> {
            action.destination?.let { dest ->
                navController.replace(dest, action.data.mapValues { it.value as Any })
            }
        }
        "POP_TO_ROOT" -> navController.popToRoot()
    }
}
