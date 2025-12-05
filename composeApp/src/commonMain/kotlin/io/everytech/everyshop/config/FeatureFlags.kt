package io.everytech.everyshop.config

/**
 * Feature flags for enabling/disabling template features.
 * 
 * 🎯 CUSTOMIZATION POINT
 * 
 * Use this to customize which features are included in your app.
 */
object FeatureFlags {
    /** Enable wishlist functionality */
    const val ENABLE_WISHLIST = false // TODO: Implement wishlist
    
    /** Enable order history (requires authentication) */
    const val ENABLE_ORDER_HISTORY = false // TODO: Implement auth
    
    /** Enable product search */
    const val ENABLE_SEARCH = true
    
    /** Enable offline caching */
    const val ENABLE_OFFLINE_MODE = true
    
    /** Enable analytics tracking */
    const val ENABLE_ANALYTICS = false // TODO: Configure analytics
    
    /** Enable debug logging */
    const val ENABLE_DEBUG_LOGGING = true
}
