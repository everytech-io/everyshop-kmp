package io.everytech.every_app.data.models

import kotlinx.serialization.Serializable

/**
 * Represents a mini-app in the EveryApp platform.
 *
 * Mini-apps are self-contained applications that run within the EveryAppSandbox.
 * They are defined by EverySpec JSON files and rendered using EveryUI components.
 *
 * @param id Unique identifier for the app
 * @param name Display name shown in the app list
 * @param description Brief description of what the app does
 * @param icon Optional icon URL or asset path
 * @param startScreen The initial screen ID to display when app launches
 * @param author The creator of the mini-app
 * @param version Version string for the mini-app
 *
 * Example:
 * ```
 * val shopifyApp = App(
 *     id = "shopify_demo",
 *     name = "Shopify Products",
 *     description = "Browse products from a Shopify store",
 *     startScreen = "product_list",
 *     author = "EveryApp Team",
 *     version = "1.0.0"
 * )
 * ```
 */
@Serializable
data class App(
    val id: String,
    val name: String,
    val description: String,
    val icon: String? = null,
    val startScreen: String,
    val author: String = "Unknown",
    val version: String = "1.0.0"
)

/**
 * Wrapper for the apps list JSON response.
 */
@Serializable
data class AppsResponse(
    val apps: List<App>
)
