package io.everytech.everyshop.config

import androidx.compose.ui.graphics.Color

/**
 * Brand configuration for customizing the app's visual identity.
 * 
 * 🎯 PRIMARY CUSTOMIZATION POINT
 * 
 * Change these values to rebrand the app for your store.
 *
 * Example:
 * ```kotlin
 * object BrandConfig {
 *     const val APP_NAME = "My Awesome Store"
 *     val PRIMARY_COLOR = Color(0xFF6750A4)
 *     val SECONDARY_COLOR = Color(0xFF625B71)
 * }
 * ```
 */
object BrandConfig {
    /** App name displayed in UI and app stores */
    const val APP_NAME = "EVERYLUXE TOYS"
    
    /** Primary brand color - Black (from website theme) */
    val PRIMARY_COLOR = Color(0xFF000000)
    
    /** Secondary brand color - Dark green accent (from website theme) */
    val SECONDARY_COLOR = Color(0xFF010E09)
    
    /** Tertiary brand color - Light gray for backgrounds */
    val TERTIARY_COLOR = Color(0xFFF0F0F0)
    
    /** Error color (from website theme) */
    val ERROR_COLOR = Color(0xFFF44336)
    
    /** Support email for customer inquiries */
    const val SUPPORT_EMAIL = "support@everyluxe.co"
    
    /** Store tagline */
    const val TAGLINE = "Go-to-shop for premium collectible"
    
    /** Store categories */
    val CATEGORIES = listOf("POPMART", "LABUBU", "NOMMI", "LIILA CAT", "BLIND BOX")
}
