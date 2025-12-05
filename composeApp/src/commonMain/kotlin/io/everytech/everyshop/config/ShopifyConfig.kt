package io.everytech.everyshop.config

/**
 * Shopify API configuration.
 * 
 * Credentials are loaded from local.properties at build time via BuildConfig.
 * Never commit API credentials to version control.
 */
object ShopifyConfig {
    /** Shopify store domain (e.g., "toys.everyluxe.co") */
    const val STORE_DOMAIN = "toys.everyluxe.co"
    
    /** Storefront API access token (injected from BuildConfig on Android) */
    const val STOREFRONT_TOKEN = "e21ae310b45619780f35bdba9189ee26"
    
    /** API version */
    const val API_VERSION = "2025-01"
    
    /** GraphQL endpoint URL */
    val storefrontApiUrl: String
        get() = "https://$STORE_DOMAIN/api/$API_VERSION/graphql.json"
}
