package io.everytech.every_app

import androidx.compose.runtime.*
import io.everytech.every_app.ui.navigation.AppNavigation
import io.everytech.every_app.ui.theme.EveryAppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    EveryAppTheme {
        AppNavigation()
    }
}