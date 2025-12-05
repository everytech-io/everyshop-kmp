package io.everytech.every_app

import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import io.everytech.every_app.data.auth.FirebaseProvider
import io.everytech.every_app.data.repository.UserRepositoryImpl
import io.everytech.every_app.everyui.theme.EveryUiTheme
import io.everytech.every_app.ui.navigation.AppNavigation
import io.everytech.every_app.ui.viewmodel.AuthViewModel
import io.everytech.every_app.ui.viewmodel.ProfileViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    // Initialize ViewModels
    val authViewModel = remember {
        AuthViewModel(FirebaseProvider.authManager)
    }
    
    val profileViewModel = remember {
        ProfileViewModel(UserRepositoryImpl())
    }
    
    EveryUiTheme(
        primaryColor = Color(0xFF6750A4),
        secondaryColor = Color(0xFF625B71),
        tertiaryColor = Color(0xFF7D5260)
    ) {
        AppNavigation(
            authViewModel = authViewModel,
            profileViewModel = profileViewModel
        )
    }
}