package io.everytech.every_app.everyspec

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.everytech.every_app.data.models.EverySpecAction
import io.everytech.every_app.data.models.EverySpecComponent
import io.everytech.every_app.data.models.EverySpecScreen
import io.everytech.every_app.everyui.components.EveryButton
import io.everytech.every_app.everyui.components.EveryCard
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryButtonConfig
import io.everytech.every_app.everyui.config.EveryButtonStyle
import io.everytech.every_app.everyui.config.EveryTextConfig
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.everyui.sandbox.EveryNavController

/**
 * Renders EverySpec screen definitions using EveryUI components.
 *
 * The renderer takes EverySpec JSON-like data models and converts them into
 * Compose UI using the EveryUI design system components.
 *
 * @see EverySpecScreen
 * @see EverySpecComponent
 */
object EverySpecRenderer {
    
    /**
     * Render a complete EverySpec screen.
     *
     * @param screen The screen definition to render
     * @param navController Navigation controller for handling actions
     * @param modifier Optional modifier
     */
    @Composable
    fun RenderScreen(
        screen: EverySpecScreen,
        navController: EveryNavController,
        modifier: Modifier = Modifier
    ) {
        // If root component is LazyColumn, render directly (it handles its own scrolling)
        if (screen.content is EverySpecComponent.LazyColumn) {
            RenderComponent(
                component = screen.content,
                navController = navController
            )
        } else {
            // For other components, wrap in scrollable Column
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                RenderComponent(
                    component = screen.content,
                    navController = navController
                )
            }
        }
    }
    
    /**
     * Render a single EverySpec component.
     *
     * @param component The component to render
     * @param navController Navigation controller for handling actions
     */
    @Composable
    fun RenderComponent(
        component: EverySpecComponent,
        navController: EveryNavController
    ) {
        when (component) {
            is EverySpecComponent.Text -> RenderText(component)
            is EverySpecComponent.Button -> RenderButton(component, navController)
            is EverySpecComponent.Card -> RenderCard(component, navController)
            is EverySpecComponent.Column -> RenderColumn(component, navController)
            is EverySpecComponent.Row -> RenderRow(component, navController)
            is EverySpecComponent.LazyColumn -> RenderLazyColumn(component, navController)
            is EverySpecComponent.Image -> RenderImage(component)
            is EverySpecComponent.Spacer -> RenderSpacer(component)
        }
    }
    
    @Composable
    private fun RenderText(component: EverySpecComponent.Text) {
        val style = when (component.textStyle.uppercase()) {
            "DISPLAY" -> EveryTextStyle.Display
            "HEADLINE" -> EveryTextStyle.Headline
            "TITLE" -> EveryTextStyle.Title
            "BODY" -> EveryTextStyle.Body
            "LABEL" -> EveryTextStyle.Label
            else -> EveryTextStyle.Body
        }
        
        EveryText(
            text = component.text,
            config = EveryTextConfig(style = style)
        )
    }
    
    @Composable
    private fun RenderButton(
        component: EverySpecComponent.Button,
        navController: EveryNavController
    ) {
        val style = when (component.buttonStyle.uppercase()) {
            "FILLED" -> EveryButtonStyle.Filled
            "OUTLINED" -> EveryButtonStyle.Outlined
            "TEXT" -> EveryButtonStyle.Text
            else -> EveryButtonStyle.Filled
        }
        
        EveryButton(
            text = component.text,
            onClick = { handleAction(component.action, navController) },
            config = EveryButtonConfig(style = style),
            modifier = Modifier.fillMaxWidth()
        )
    }
    
    @Composable
    private fun RenderCard(
        component: EverySpecComponent.Card,
        navController: EveryNavController
    ) {
        EveryCard(
            modifier = Modifier.fillMaxWidth(),
            onClick = component.action?.let { action ->
                { handleAction(action, navController) }
            }
        ) {
            component.children.forEach { child ->
                RenderComponent(child, navController)
            }
        }
    }
    
    @Composable
    private fun RenderColumn(
        component: EverySpecComponent.Column,
        navController: EveryNavController
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(component.spacing.dp)
        ) {
            component.children.forEach { child ->
                RenderComponent(child, navController)
            }
        }
    }
    
    @Composable
    private fun RenderRow(
        component: EverySpecComponent.Row,
        navController: EveryNavController
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(component.spacing.dp)
        ) {
            component.children.forEach { child ->
                RenderComponent(child, navController)
            }
        }
    }
    
    @Composable
    private fun RenderLazyColumn(
        component: EverySpecComponent.LazyColumn,
        navController: EveryNavController
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = 16.dp  // Bottom padding to prevent cutoff
            ),
            verticalArrangement = Arrangement.spacedBy(component.spacing.dp)
        ) {
            items(component.items, key = { it.id }) { item ->
                RenderComponent(item, navController)
            }
        }
    }
    
    @Composable
    private fun RenderImage(component: EverySpecComponent.Image) {
        // TODO: Implement image loading with Coil
        EveryText(
            text = "[Image: ${component.url}]",
            config = EveryTextConfig(style = EveryTextStyle.Label)
        )
    }
    
    @Composable
    private fun RenderSpacer(component: EverySpecComponent.Spacer) {
        Spacer(modifier = Modifier.height(component.height.dp))
    }
    
    private fun handleAction(action: EverySpecAction?, navController: EveryNavController) {
        action ?: return
        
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
            "EXIT_APP" -> navController.pop() // Will trigger exit at root
        }
    }
}
