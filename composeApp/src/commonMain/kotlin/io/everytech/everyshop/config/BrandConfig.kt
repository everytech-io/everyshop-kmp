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
    const val APP_NAME = "EveryLuxe Toys"
    
    /** Primary brand color (buttons, highlights) */
    val PRIMARY_COLOR = Color(0xFFE91E63) // Pink for toys
    
    /** Secondary brand color (accents) */
    val SECONDARY_COLOR = Color(0xFF9C27B0) // Purple
    
    /** Tertiary brand color (additional accents) */
    val TERTIARY_COLOR = Color(0xFFFF9800) // Orange
    
    /** Support email for customer inquiries */
    const val SUPPORT_EMAIL = "support@everyluxe.co"
    
    /** Store tagline */
    const val TAGLINE = "Premium Toys for Every Child"
}
