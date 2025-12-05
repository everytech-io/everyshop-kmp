package io.everytech.everyshop.config

/**
 * Shopify API configuration.
 * 
 * Credentials are loaded from local.properties at build time via BuildConfig.
 * Never commit API credentials to version control.
 * 
 * To configure for your store:
 * 1. Add your store domain and token to local.properties
 * 2. Rebuild the app
 */
expect object ShopifyConfig {
    /** Shopify store domain (e.g., "your-store.myshopify.com") */
    val STORE_DOMAIN: String
    
    /** Storefront API access token */
    val STOREFRONT_TOKEN: String
    
    /** API version */
    val API_VERSION: String
    
    /** GraphQL endpoint URL */
    val storefrontApiUrl: String
}
