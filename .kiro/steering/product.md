# Product Overview

**EveryShop** is a Kotlin Multiplatform mobile e-commerce application template that integrates with Shopify's Storefront API.

## Core Concepts

- **Store-Agnostic Design**: The app works with ANY Shopify store by configuring credentials in `local.properties`
- **Shopify Storefront API**: Uses GraphQL to fetch products, collections, and handle cart operations
- **EveryDesign**: A simplified design system built on Material 3 that provides opinionated, easy-to-use components
- **Multi-platform**: Shared business logic and UI across Android and iOS

## Key Features

- Product browsing with search and category filtering
- Shopping cart functionality
- User profile and account management
- Cross-platform support for Android and iOS
- Bottom navigation with Products, Cart, and Profile tabs
- Dynamic theming based on store branding

## Store-Agnostic Requirements

**CRITICAL**: All code must be store-agnostic and work with any Shopify store:

1. **No Hardcoded Store Data**: Never hardcode store-specific product IDs, collection handles, or store domains in the code
2. **Configuration-Based**: All store-specific values must come from `local.properties` or `BuildConfig`
3. **Generic UI**: UI components should adapt to any store's products and branding
4. **API-Driven**: All data must come from Shopify Storefront API, not hardcoded JSON files
5. **Platform-Specific Config**: Use `expect/actual` pattern for configuration that differs between platforms

## Configuration

Store credentials are configured in `local.properties`:
```properties
shopify.store.domain=your-store.myshopify.com
shopify.storefront.token=your_storefront_access_token
```

## Target Platforms

- Android (minSdk 24, targetSdk 36)
- iOS (arm64 and simulator)
