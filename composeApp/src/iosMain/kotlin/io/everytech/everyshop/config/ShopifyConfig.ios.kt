package io.everytech.everyshop.config

/**
 * iOS implementation of ShopifyConfig.
 * 
 * TODO: For iOS, you'll need to configure these values in your Info.plist
 * or use a configuration file. For now, using placeholder values.
 */
actual object ShopifyConfig {
    // TODO: Load from iOS configuration
    actual val STORE_DOMAIN: String = "toys.everyluxe.co"
    actual val STOREFRONT_TOKEN: String = "e21ae310b45619780f35bdba9189ee26"
    actual val API_VERSION: String = "2025-01"
    
    actual val storefrontApiUrl: String
        get() = "https://$STORE_DOMAIN/api/$API_VERSION/graphql.json"
}
