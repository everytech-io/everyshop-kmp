package io.everytech.everyshop.config

import io.everytech.everyshop.BuildConfig

/**
 * Android implementation of ShopifyConfig.
 * Loads credentials from BuildConfig which are injected at build time.
 */
actual object ShopifyConfig {
    actual val STORE_DOMAIN: String = BuildConfig.SHOPIFY_STORE_DOMAIN
    actual val STOREFRONT_TOKEN: String = BuildConfig.SHOPIFY_STOREFRONT_TOKEN
    actual val API_VERSION: String = "2025-01"
    
    actual val storefrontApiUrl: String
        get() = "https://$STORE_DOMAIN/api/$API_VERSION/graphql.json"
}
