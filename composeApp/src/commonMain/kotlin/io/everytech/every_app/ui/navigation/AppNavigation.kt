package io.everytech.every_app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.everytech.every_app.ui.components.BottomNavBar
import io.everytech.every_app.ui.screens.HomeScreen
import io.everytech.every_app.ui.screens.MiniAppScreen
import io.everytech.every_app.ui.screens.MyAppsScreen
import io.everytech.every_app.ui.screens.ProfileScreen

@Composable
fun AppNavigation(
    authViewModel: io.everytech.every_app.ui.viewmodel.AuthViewModel,
    profileViewModel: io.everytech.every_app.ui.viewmodel.ProfileViewModel
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    // Hide bottom bar when in mini-app
    val showBottomBar = currentRoute?.startsWith("mini_app") != true
    
    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(navController)
            }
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
                ProfileScreen(authViewModel = authViewModel)
            }
            composable("mini_app/{appId}") { backStackEntry ->
                val appId = backStackEntry.arguments?.getString("appId") ?: ""
                MiniAppScreen(
                    appId = appId,
                    navController = navController
                )
            }
        }
    }
}
