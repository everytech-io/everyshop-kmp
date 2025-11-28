package io.everytech.every_app

import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import io.everytech.every_app.everyui.theme.EveryUiTheme
import io.everytech.every_app.ui.navigation.AppNavigation
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    EveryUiTheme(
        primaryColor = Color(0xFF6750A4),
        secondaryColor = Color(0xFF625B71),
        tertiaryColor = Color(0xFF7D5260)
    ) {
        AppNavigation()
    }
}