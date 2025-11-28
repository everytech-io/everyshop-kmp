package io.everytech.every_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import io.everytech.every_app.data.mock.MockData
import io.everytech.every_app.everyui.components.EveryCard
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryTextConfig
import io.everytech.every_app.everyui.config.EveryTextStyle

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        EveryText(
            text = "Discover Apps",
            config = EveryTextConfig(style = EveryTextStyle.Headline)
        )
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(MockData.apps, key = { it.id }) { app ->
                EveryCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        navController.navigate("mini_app/${app.id}")
                    }
                ) {
                    EveryText(
                        text = app.name,
                        config = EveryTextConfig(style = EveryTextStyle.Title)
                    )
                    EveryText(
                        text = app.description,
                        config = EveryTextConfig(style = EveryTextStyle.Body)
                    )
                    EveryText(
                        text = "by ${app.author} • v${app.version}",
                        config = EveryTextConfig(style = EveryTextStyle.Label)
                    )
                }
            }
        }
    }
}
