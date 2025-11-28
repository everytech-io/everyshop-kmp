package io.everytech.every_app.data.mock

import io.everytech.every_app.data.models.ActionType
import io.everytech.every_app.data.models.App
import io.everytech.every_app.data.models.ButtonStyle
import io.everytech.every_app.data.models.SDUIAction
import io.everytech.every_app.data.models.SDUIComponent
import io.everytech.every_app.data.models.SDUIScreen
import io.everytech.every_app.data.models.TextStyle

/**
 * Mock data for testing SDUI rendering.
 *
 * Provides sample apps and screen definitions for development and testing.
 */
object MockData {
    
    /**
     * Sample mini-apps available in the platform.
     */
    val apps = listOf(
        App(
            id = "shopify_demo",
            name = "Shopify Products",
            description = "Browse products from a Shopify store",
            startScreen = "product_list",
            author = "EveryApp Team",
            version = "1.0.0"
        ),
        App(
            id = "todo_app",
            name = "Todo List",
            description = "Simple task management app",
            startScreen = "todo_list",
            author = "EveryApp Team",
            version = "1.0.0"
        ),
        App(
            id = "weather_app",
            name = "Weather",
            description = "Check the weather forecast",
            startScreen = "weather_home",
            author = "EveryApp Team",
            version = "1.0.0"
        )
    )
    
    /**
     * Get screen definition by app ID and screen ID.
     */
    fun getScreen(appId: String, screenId: String): SDUIScreen? {
        return when (appId) {
            "shopify_demo" -> getShopifyScreen(screenId)
            "todo_app" -> getTodoScreen(screenId)
            "weather_app" -> getWeatherScreen(screenId)
            else -> null
        }
    }
    
    /**
     * Get screen title by app ID and screen ID.
     */
    fun getScreenTitle(appId: String, screenId: String): String {
        return getScreen(appId, screenId)?.title ?: "Unknown"
    }
    
    // ==================== Shopify Demo Screens ====================
    
    private fun getShopifyScreen(screenId: String): SDUIScreen? {
        return when (screenId) {
            "product_list" -> shopifyProductListScreen
            "product_detail" -> shopifyProductDetailScreen
            else -> null
        }
    }
    
    private val shopifyProductListScreen = SDUIScreen(
        id = "product_list",
        title = "Products",
        content = SDUIComponent.LazyColumn(
            id = "product_list_column",
            spacing = 12,
            items = listOf(
                createProductCard(
                    id = "1",
                    title = "Premium Wireless Headphones",
                    price = "$299.99",
                    description = "High-quality audio with noise cancellation"
                ),
                createProductCard(
                    id = "2",
                    title = "Smart Watch Pro",
                    price = "$449.99",
                    description = "Track your fitness and stay connected"
                ),
                createProductCard(
                    id = "3",
                    title = "Portable Bluetooth Speaker",
                    price = "$79.99",
                    description = "Powerful sound in a compact design"
                ),
                createProductCard(
                    id = "4",
                    title = "Wireless Charging Pad",
                    price = "$39.99",
                    description = "Fast charging for all Qi-enabled devices"
                ),
                createProductCard(
                    id = "5",
                    title = "USB-C Hub Adapter",
                    price = "$59.99",
                    description = "Connect all your devices with one hub"
                )
            )
        )
    )
    
    private fun createProductCard(
        id: String,
        title: String,
        price: String,
        description: String
    ): SDUIComponent.Card {
        return SDUIComponent.Card(
            id = "product_card_$id",
            action = SDUIAction(
                type = ActionType.PUSH,
                destination = "product_detail",
                data = mapOf("productId" to id, "title" to title, "price" to price)
            ),
            children = listOf(
                SDUIComponent.Column(
                    id = "product_content_$id",
                    spacing = 8,
                    children = listOf(
                        SDUIComponent.Text(
                            id = "product_title_$id",
                            text = title,
                            style = TextStyle.TITLE
                        ),
                        SDUIComponent.Text(
                            id = "product_price_$id",
                            text = price,
                            style = TextStyle.HEADLINE
                        ),
                        SDUIComponent.Text(
                            id = "product_desc_$id",
                            text = description,
                            style = TextStyle.BODY
                        )
                    )
                )
            )
        )
    }
    
    private val shopifyProductDetailScreen = SDUIScreen(
        id = "product_detail",
        title = "Product Details",
        content = SDUIComponent.Column(
            id = "detail_column",
            spacing = 16,
            children = listOf(
                SDUIComponent.Text(
                    id = "detail_title",
                    text = "Product Name",
                    style = TextStyle.DISPLAY
                ),
                SDUIComponent.Text(
                    id = "detail_price",
                    text = "$299.99",
                    style = TextStyle.HEADLINE
                ),
                SDUIComponent.Spacer(id = "spacer_1", height = 16),
                SDUIComponent.Text(
                    id = "detail_description_label",
                    text = "Description",
                    style = TextStyle.TITLE
                ),
                SDUIComponent.Text(
                    id = "detail_description",
                    text = "This is a detailed description of the product. It includes all the features and specifications that make this product great.",
                    style = TextStyle.BODY
                ),
                SDUIComponent.Spacer(id = "spacer_2", height = 24),
                SDUIComponent.Button(
                    id = "add_to_cart_btn",
                    text = "Add to Cart",
                    style = ButtonStyle.FILLED
                ),
                SDUIComponent.Button(
                    id = "back_btn",
                    text = "Back to Products",
                    style = ButtonStyle.OUTLINED,
                    action = SDUIAction(type = ActionType.POP)
                )
            )
        )
    )
    
    // ==================== Todo App Screens ====================
    
    private fun getTodoScreen(screenId: String): SDUIScreen? {
        return when (screenId) {
            "todo_list" -> todoListScreen
            else -> null
        }
    }
    
    private val todoListScreen = SDUIScreen(
        id = "todo_list",
        title = "My Tasks",
        content = SDUIComponent.Column(
            id = "todo_column",
            spacing = 12,
            children = listOf(
                SDUIComponent.Card(
                    id = "task_1",
                    children = listOf(
                        SDUIComponent.Text(id = "task_1_text", text = "Buy groceries", style = TextStyle.BODY)
                    )
                ),
                SDUIComponent.Card(
                    id = "task_2",
                    children = listOf(
                        SDUIComponent.Text(id = "task_2_text", text = "Finish project report", style = TextStyle.BODY)
                    )
                ),
                SDUIComponent.Card(
                    id = "task_3",
                    children = listOf(
                        SDUIComponent.Text(id = "task_3_text", text = "Call mom", style = TextStyle.BODY)
                    )
                )
            )
        )
    )
    
    // ==================== Weather App Screens ====================
    
    private fun getWeatherScreen(screenId: String): SDUIScreen? {
        return when (screenId) {
            "weather_home" -> weatherHomeScreen
            else -> null
        }
    }
    
    private val weatherHomeScreen = SDUIScreen(
        id = "weather_home",
        title = "Weather",
        content = SDUIComponent.Column(
            id = "weather_column",
            spacing = 16,
            children = listOf(
                SDUIComponent.Text(
                    id = "location",
                    text = "San Francisco, CA",
                    style = TextStyle.HEADLINE
                ),
                SDUIComponent.Text(
                    id = "temperature",
                    text = "72°F",
                    style = TextStyle.DISPLAY
                ),
                SDUIComponent.Text(
                    id = "condition",
                    text = "Partly Cloudy",
                    style = TextStyle.TITLE
                ),
                SDUIComponent.Spacer(id = "spacer", height = 24),
                SDUIComponent.Card(
                    id = "forecast_card",
                    children = listOf(
                        SDUIComponent.Text(
                            id = "forecast_title",
                            text = "5-Day Forecast",
                            style = TextStyle.TITLE
                        ),
                        SDUIComponent.Text(
                            id = "forecast_data",
                            text = "Mon: 70°F | Tue: 68°F | Wed: 72°F | Thu: 75°F | Fri: 73°F",
                            style = TextStyle.BODY
                        )
                    )
                )
            )
        )
    )
}
