# Shopify Integration Guide

## Store-Agnostic Architecture

EveryShop is designed to work with **ANY** Shopify store without code changes. All store-specific configuration is externalized.

## Configuration

### Local Development

Store credentials are configured in `local.properties` (never commit this file):

```properties
shopify.store.domain=your-store.myshopify.com
shopify.storefront.token=your_storefront_access_token
```

### Platform-Specific Implementation

The app uses Kotlin Multiplatform's `expect/actual` pattern for configuration:

- **Common**: `ShopifyConfig.kt` - Defines the interface
- **Android**: `ShopifyConfig.android.kt` - Loads from BuildConfig (injected at build time)
- **iOS**: `ShopifyConfig.ios.kt` - Loads from iOS configuration

## Shopify Storefront API

### API Version

Currently using: `2025-01`

### Authentication

Uses Storefront API access token (public token, safe for client-side use):
- Header: `X-Shopify-Storefront-Access-Token`
- Token is read-only and scoped to storefront operations

### Available Queries

1. **Get Products** - Fetches all products with pagination
2. **Get Collections** - Fetches product collections/categories
3. **Get Products by Collection** - Fetches products filtered by collection

### GraphQL Schema

All queries follow Shopify's Storefront API GraphQL schema:
- Products include: id, title, description, handle, vendor, productType, priceRange, images, variants
- Collections include: id, title, description, handle, image
- Variants include: id, title, price, availableForSale, selectedOptions

## Store-Agnostic Rules

### ✅ DO:

1. **Use API data exclusively** - All product/collection data comes from Shopify API
2. **Generic UI components** - Components adapt to any product structure
3. **Configuration-based** - Store domain and tokens from config files
4. **Handle missing data gracefully** - Not all stores have the same fields populated
5. **Currency-agnostic** - Support any currency code from Shopify

### ❌ DON'T:

1. **Hardcode store domains** - Never put store URLs in code
2. **Hardcode product IDs** - Products vary by store
3. **Hardcode collection handles** - Collections are store-specific
4. **Assume specific product types** - Different stores have different categories
5. **Hardcode branding** - Use BrandConfig for store-specific branding

## Testing with Different Stores

To test with a different Shopify store:

1. Update `local.properties` with new credentials
2. Rebuild the app (`./gradlew clean assembleDebug`)
3. Install and run - no code changes needed!

## Branding Configuration

Store branding is configured in `BrandConfig.kt`:
- App name
- Primary/secondary/accent colors
- Logo (future)

This can be dynamically loaded from Shopify's shop metadata in future versions.

## Future Enhancements

- Dynamic branding from Shopify shop API
- Multi-store support (switch stores in-app)
- Checkout integration
- Customer authentication
- Order history
- Wishlist functionality
