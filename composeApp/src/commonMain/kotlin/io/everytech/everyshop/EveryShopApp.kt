package io.everytech.everyshop

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.everytech.everyshop.everydesign.theme.EveryTheme
import io.everytech.everyshop.ui.screens.HomeScreen

@Composable
fun EveryShopApp() {
    EveryTheme {
        val navController = rememberNavController()
        
        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable("home") {
                HomeScreen(
                    onCollectionClick = { handle ->
                        navController.navigate("products/$handle")
                    }
                )
            }
            
            composable("products/{handle}") {
                // TODO: Product list screen
            }
        }
    }
}
