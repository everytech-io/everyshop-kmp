package io.everytech.every_app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.everytech.every_app.ui.components.BottomNavBar
import io.everytech.every_app.ui.screens.HomeScreen
import io.everytech.every_app.ui.screens.MyAppsScreen
import io.everytech.every_app.ui.screens.ProfileScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = {
            BottomNavBar(navController)
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") {
                HomeScreen(navController)
            }
            composable("my_apps") {
                MyAppsScreen()
            }
            composable("profile") {
                ProfileScreen()
            }
        }
    }
}
