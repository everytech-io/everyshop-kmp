package io.everytech.every_app.sdui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.everytech.every_app.data.models.ActionType
import io.everytech.every_app.data.models.ButtonStyle
import io.everytech.every_app.data.models.SDUIAction
import io.everytech.every_app.data.models.SDUIComponent
import io.everytech.every_app.data.models.SDUIScreen
import io.everytech.every_app.data.models.TextStyle
import io.everytech.every_app.everyui.components.EveryButton
import io.everytech.every_app.everyui.components.EveryCard
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryButtonConfig
import io.everytech.every_app.everyui.config.EveryButtonStyle
import io.everytech.every_app.everyui.config.EveryTextConfig
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.everyui.sandbox.EveryNavAction
import io.everytech.every_app.everyui.sandbox.EveryNavController

/**
 * Renders SDUI screen definitions using EveryUI components.
 *
 * The renderer takes SDUI JSON-like data models and converts them into
 * Compose UI using the EveryUI design system components.
 *
 * @see SDUIScreen
 * @see SDUIComponent
 */
object SDUIRenderer {
    
    /**
     * Render a complete SDUI screen.
     *
     * @param screen The screen definition to render
     * @param navController Navigation controller for handling actions
     * @param modifier Optional modifier
     */
    @Composable
    fun RenderScreen(
        screen: SDUIScreen,
        navController: EveryNavController,
        modifier: Modifier = Modifier
    ) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            RenderComponent(
                component = screen.content,
                navController = navController
            )
        }
    }
    
    /**
     * Render a single SDUI component.
     *
     * @param component The component to render
     * @param navController Navigation controller for handling actions
     */
    @Composable
    fun RenderComponent(
        component: SDUIComponent,
        navController: EveryNavController
    ) {
        when (component) {
            is SDUIComponent.Text -> RenderText(component)
            is SDUIComponent.Button -> RenderButton(component, navController)
            is SDUIComponent.Card -> RenderCard(component, navController)
            is SDUIComponent.Column -> RenderColumn(component, navController)
            is SDUIComponent.Row -> RenderRow(component, navController)
            is SDUIComponent.LazyColumn -> RenderLazyColumn(component, navController)
            is SDUIComponent.Image -> RenderImage(component)
            is SDUIComponent.Spacer -> RenderSpacer(component)
        }
    }
    
    @Composable
    private fun RenderText(component: SDUIComponent.Text) {
        val style = when (component.style) {
            TextStyle.DISPLAY -> EveryTextStyle.Display
            TextStyle.HEADLINE -> EveryTextStyle.Headline
            TextStyle.TITLE -> EveryTextStyle.Title
            TextStyle.BODY -> EveryTextStyle.Body
            TextStyle.LABEL -> EveryTextStyle.Label
        }
        
        EveryText(
            text = component.text,
            config = EveryTextConfig(style = style)
        )
    }
    
    @Composable
    private fun RenderButton(
        component: SDUIComponent.Button,
        navController: EveryNavController
    ) {
        val style = when (component.style) {
            ButtonStyle.FILLED -> EveryButtonStyle.Filled
            ButtonStyle.OUTLINED -> EveryButtonStyle.Outlined
            ButtonStyle.TEXT -> EveryButtonStyle.Text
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
        component: SDUIComponent.Card,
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
        component: SDUIComponent.Column,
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
        component: SDUIComponent.Row,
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
        component: SDUIComponent.LazyColumn,
        navController: EveryNavController
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(component.spacing.dp)
        ) {
            items(component.items, key = { it.id }) { item ->
                RenderComponent(item, navController)
            }
        }
    }
    
    @Composable
    private fun RenderImage(component: SDUIComponent.Image) {
        // TODO: Implement image loading with Coil
        EveryText(
            text = "[Image: ${component.url}]",
            config = EveryTextConfig(style = EveryTextStyle.Label)
        )
    }
    
    @Composable
    private fun RenderSpacer(component: SDUIComponent.Spacer) {
        Spacer(modifier = Modifier.height(component.height.dp))
    }
    
    private fun handleAction(action: SDUIAction?, navController: EveryNavController) {
        action ?: return
        
        when (action.type) {
            ActionType.PUSH -> {
                action.destination?.let { dest ->
                    navController.push(dest, action.data.mapValues { it.value as Any })
                }
            }
            ActionType.POP -> navController.pop()
            ActionType.REPLACE -> {
                action.destination?.let { dest ->
                    navController.replace(dest, action.data.mapValues { it.value as Any })
                }
            }
            ActionType.POP_TO_ROOT -> navController.popToRoot()
            ActionType.EXIT_APP -> navController.pop() // Will trigger exit at root
        }
    }
}
