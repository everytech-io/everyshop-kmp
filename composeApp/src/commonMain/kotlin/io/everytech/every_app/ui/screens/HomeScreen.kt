package io.everytech.every_app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import io.everytech.every_app.everyui.components.EveryButton
import io.everytech.every_app.everyui.components.EveryCard
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryTextConfig
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.ui.viewmodel.HomeUiState
import io.everytech.every_app.ui.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = viewModel { HomeViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()
    
    when (val state = uiState) {
        is HomeUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        
        is HomeUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    EveryText(
                        text = "Error loading apps",
                        config = EveryTextConfig(style = EveryTextStyle.Headline)
                    )
                    EveryText(
                        text = state.message,
                        config = EveryTextConfig(style = EveryTextStyle.Body)
                    )
                    EveryButton(
                        text = "Retry",
                        onClick = { viewModel.loadApps() }
                    )
                }
            }
        }
        
        is HomeUiState.Success -> {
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
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        top = 16.dp,
                        bottom = 16.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.apps, key = { it.id }) { app ->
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
    }
}
