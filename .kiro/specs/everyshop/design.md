# Design Document

## Overview

EveryShop is a **boilerplate template** for building production-ready Shopify mobile apps with Kotlin Multiplatform and Compose Multiplatform. The template provides a complete e-commerce foundation that developers can clone, configure with their Shopify credentials, and customize for their brand.

### Core Design Principles

1. **Template-First Architecture**: Every component is designed to be easily customizable with clear extension points
2. **Minimal but Complete**: Include only essential features, avoid over-engineering, maintain clarity
3. **Configuration Over Code**: Brand customization through config files, not code changes
4. **AI-Assisted Development**: MCP integration and comprehensive documentation for AI IDE support
5. **Production Ready**: Error handling, offline support, accessibility, and analytics built-in

### Key Components

**EveryDesign System**: A comprehensive Material 3-based design system with:
- Advanced theming (brand colors, typography, spacing)
- 10+ pre-built components (Button, Card, Text, TextField, Image, Chip, Badge, BottomSheet, Dialog, Snackbar)
- WCAG 2.1 AA accessibility compliance
- Light/dark mode support
- Single config file for rebranding

**Shopify Integration**: 
- Storefront API via GraphQL (Ktor client)
- MCP server for AI-assisted development
- Official Shopify CLI backend integration
- Cart management with local persistence
- Checkout via Shopify web URL

**Template Features**:
- Product browsing by collection
- Product detail with variant selection
- Shopping cart and checkout
- Search functionality
- Order history (with auth)
- Wishlist
- Offline caching

## Architecture

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    EveryShop Template                        │
│                  (Kotlin Multiplatform)                      │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  ┌──────────────────────────────────────────────────────┐  │
│  │              UI Layer (Compose MP)                    │  │
│  │  ┌────────────┐  ┌────────────┐  ┌────────────┐      │  │
│  │  │   Home     │  │   Search   │  │    Cart    │      │  │
│  │  │  Screen    │  │   Screen   │  │   Screen   │      │  │
│  │  └─────┬──────┘  └─────┬──────┘  └─────┬──────┘      │  │
│  │        │               │               │              │  │
│  │        └───────────────┴───────────────┘              │  │
│  │                        │                               │  │
│  │                        ▼                               │  │
│  │              ┌──────────────────┐                     │  │
│  │              │   ViewModels     │                     │  │
│  │              │  (State Mgmt)    │                     │  │
│  │              └────────┬─────────┘                     │  │
│  └───────────────────────┼──────────────────────────────┘  │
│                          │                                  │
│  ┌───────────────────────┼──────────────────────────────┐  │
│  │           Domain Layer (Use Cases)                    │  │
│  │              └────────┬─────────┘                     │  │
│  └───────────────────────┼──────────────────────────────┘  │
│                          │                                  │
│  ┌───────────────────────┼──────────────────────────────┐  │
│  │              Data Layer                               │  │
│  │  ┌──────────────┐  ┌──────────────┐  ┌────────────┐ │  │
│  │  │ Repositories │  │  Local Cache │  │  API Client│ │  │
│  │  └──────┬───────┘  └──────┬───────┘  └─────┬──────┘ │  │
│  │         │                 │                 │        │  │
│  │         └─────────────────┴─────────────────┘        │  │
│  └───────────────────────────┼──────────────────────────┘  │
│                               │                             │
│                               ▼                             │
│                    ┌────────────────────┐                   │
│                    │  Shopify Storefront│                   │
│                    │   API (GraphQL)    │                   │
│                    └────────────────────┘                   │
└─────────────────────────────────────────────────────────────┘
```

### Module Structure

```
everyshop-template/
├── composeApp/                          # Main KMP module
│   ├── src/
│   │   ├── commonMain/kotlin/io/everytech/everyshop/
│   │   │   ├── config/                  # 🎯 CUSTOMIZATION POINT
│   │   │   │   ├── BrandConfig.kt       # App name, colors, logo
│   │   │   │   ├── ShopifyConfig.kt     # API credentials (from local.properties)
│   │   │   │   └── FeatureFlags.kt      # Enable/disable features
│   │   │   │
│   │   │   ├── everydesign/             # Design System
│   │   │   │   ├── theme/
│   │   │   │   │   ├── EveryTheme.kt    # Main theme wrapper
│   │   │   │   │   ├── Color.kt         # Color system
│   │   │   │   │   ├── Typography.kt    # Type scale
│   │   │   │   │   └── Spacing.kt       # Spacing scale
│   │   │   │   └── components/
│   │   │   │       ├── EveryButton.kt
│   │   │   │       ├── EveryCard.kt
│   │   │   │       ├── EveryText.kt
│   │   │   │       ├── EveryTextField.kt
│   │   │   │       ├── EveryImage.kt
│   │   │   │       ├── EveryChip.kt
│   │   │   │       ├── EveryBadge.kt
│   │   │   │       ├── EveryBottomSheet.kt
│   │   │   │       ├── EveryDialog.kt
│   │   │   │       └── EverySnackbar.kt
│   │   │   │
│   │   │   ├── ui/                      # UI Layer
│   │   │   │   ├── screens/
│   │   │   │   │   ├── home/
│   │   │   │   │   │   ├── HomeScreen.kt
│   │   │   │   │   │   └── CollectionListScreen.kt
│   │   │   │   │   ├── product/
│   │   │   │   │   │   ├── ProductListScreen.kt
│   │   │   │   │   │   └── ProductDetailScreen.kt
│   │   │   │   │   ├── cart/
│   │   │   │   │   │   └── CartScreen.kt
│   │   │   │   │   ├── checkout/
│   │   │   │   │   │   └── CheckoutScreen.kt
│   │   │   │   │   ├── search/
│   │   │   │   │   │   └── SearchScreen.kt
│   │   │   │   │   ├── profile/
│   │   │   │   │   │   ├── ProfileScreen.kt
│   │   │   │   │   │   └── OrderHistoryScreen.kt
│   │   │   │   │   └── wishlist/
│   │   │   │   │       └── WishlistScreen.kt
│   │   │   │   ├── viewmodel/
│   │   │   │   │   ├── HomeViewModel.kt
│   │   │   │   │   ├── ProductViewModel.kt
│   │   │   │   │   ├── CartViewModel.kt
│   │   │   │   │   ├── SearchViewModel.kt
│   │   │   │   │   └── ProfileViewModel.kt
│   │   │   │   ├── navigation/
│   │   │   │   │   └── AppNavigation.kt
│   │   │   │   └── components/          # Shared UI components
│   │   │   │       ├── ProductCard.kt
│   │   │   │       ├── CartItem.kt
│   │   │   │       └── EmptyState.kt
│   │   │   │
│   │   │   ├── domain/                  # Business Logic
│   │   │   │   ├── model/               # Domain models
│   │   │   │   │   ├── Product.kt
│   │   │   │   │   ├── Collection.kt
│   │   │   │   │   ├── Cart.kt
│   │   │   │   │   ├── Order.kt
│   │   │   │   │   └── Customer.kt
│   │   │   │   └── usecase/             # Use cases (optional, for complex logic)
│   │   │   │       └── AddToCartUseCase.kt
│   │   │   │
│   │   │   ├── data/                    # Data Layer
│   │   │   │   ├── api/
│   │   │   │   │   ├── ShopifyApiClient.kt      # 🎯 EXTENSION POINT
│   │   │   │   │   ├── GraphQLQueries.kt
│   │   │   │   │   └── dto/             # API response models
│   │   │   │   │       ├── ProductDto.kt
│   │   │   │   │       ├── CollectionDto.kt
│   │   │   │   │       └── CartDto.kt
│   │   │   │   ├── repository/
│   │   │   │   │   ├── ProductRepository.kt
│   │   │   │   │   ├── CollectionRepository.kt
│   │   │   │   │   ├── CartRepository.kt
│   │   │   │   │   └── CustomerRepository.kt
│   │   │   │   ├── cache/
│   │   │   │   │   ├── LocalCache.kt
│   │   │   │   │   └── CacheManager.kt
│   │   │   │   └── mapper/              # DTO to Domain mapping
│   │   │   │       └── ProductMapper.kt
│   │   │   │
│   │   │   ├── analytics/               # 🎯 CUSTOMIZATION POINT
│   │   │   │   ├── AnalyticsManager.kt
│   │   │   │   └── AnalyticsEvent.kt
│   │   │   │
│   │   │   └── util/                    # Utilities
│   │   │       ├── Result.kt
│   │   │       └── NetworkMonitor.kt
│   │   │
│   │   ├── androidMain/kotlin/
│   │   │   └── io/everytech/everyshop/
│   │   │       ├── Platform.android.kt
│   │   │       └── MainActivity.kt
│   │   │
│   │   └── iosMain/kotlin/
│   │       └── io/everytech/everyshop/
│   │           ├── Platform.ios.kt
│   │           └── MainViewController.kt
│   │
│   └── build.gradle.kts
│
├── .kiro/
│   ├── specs/everyshop/                 # This spec
│   ├── hooks/                           # Development automation
│   │   ├── test-on-save.json
│   │   └── validate-api.json
│   ├── steering/                        # AI assistant context
│   │   ├── architecture.md
│   │   ├── shopify-api.md
│   │   └── customization.md
│   └── settings/
│       └── mcp.json                     # MCP configuration
│
├── examples/                            # 🎯 CUSTOMIZATION EXAMPLES
│   ├── custom-product-card/
│   ├── loyalty-points/
│   └── subscription-products/
│
├── scripts/                             # Deployment scripts
│   ├── deploy-android.sh
│   └── deploy-ios.sh
│
├── README.md                            # Template overview
├── SETUP_GUIDE.md                       # Detailed setup
├── QUICK_START.md                       # 10-minute setup
├── THEMING.md                           # Design customization
└── ARCHITECTURE.md                      # Codebase structure

```

## Components and Interfaces

### Configuration Layer

#### BrandConfig (🎯 Primary Customization Point)

```kotlin
/**
 * Brand configuration for customizing the app's visual identity.
 * 
 * This is the primary customization point for template users.
 * Change these values to rebrand the app for your store.
 *
 * Example:
 * ```kotlin
 * object BrandConfig {
 *     const val APP_NAME = "My Awesome Store"
 *     val PRIMARY_COLOR = Color(0xFF6750A4)
 *     val SECONDARY_COLOR = Color(0xFF625B71)
 *     const val LOGO_RESOURCE = "drawable/my_logo.xml"
 * }
 * ```
 */
object BrandConfig {
    /** App name displayed in UI and app stores */
    const val APP_NAME = "EveryShop"
    
    /** Primary brand color (buttons, highlights) */
    val PRIMARY_COLOR = Color(0xFF6750A4)
    
    /** Secondary brand color (accents) */
    val SECONDARY_COLOR = Color(0xFF625B71)
    
    /** Tertiary brand color (additional accents) */
    val TERTIARY_COLOR = Color(0xFF7D5260)
    
    /** Path to logo resource in drawable */
    const val LOGO_RESOURCE = "drawable/logo.xml"
    
    /** Support email for customer inquiries */
    const val SUPPORT_EMAIL = "support@everyshop.com"
}
```

#### ShopifyConfig

```kotlin
/**
 * Shopify API configuration.
 * 
 * Credentials are loaded from local.properties at build time.
 * Never commit API credentials to version control.
 */
object ShopifyConfig {
    /** Shopify store domain (e.g., "my-store.myshopify.com") */
    const val STORE_DOMAIN = BuildConfig.SHOPIFY_STORE_DOMAIN
    
    /** Storefront API access token */
    const val STOREFRONT_TOKEN = BuildConfig.SHOPIFY_STOREFRONT_TOKEN
    
    /** API version */
    const val API_VERSION = "2025-01"
    
    /** GraphQL endpoint URL */
    val storefrontApiUrl: String
        get() = "https://$STORE_DOMAIN/api/$API_VERSION/graphql.json"
}
```

#### FeatureFlags

```kotlin
/**
 * Feature flags for enabling/disabling template features.
 * 
 * Use this to customize which features are included in your app.
 */
object FeatureFlags {
    /** Enable wishlist functionality */
    const val ENABLE_WISHLIST = true
    
    /** Enable order history (requires authentication) */
    const val ENABLE_ORDER_HISTORY = true
    
    /** Enable product search */
    const val ENABLE_SEARCH = true
    
    /** Enable offline caching */
    const val ENABLE_OFFLINE_MODE = true
    
    /** Enable analytics tracking */
    const val ENABLE_ANALYTICS = true
}
```


### EveryDesign System

#### EveryTheme

```kotlin
/**
 * Main theme wrapper for EveryDesign system.
 * 
 * Provides Material 3 theming with brand customization.
 * Automatically generates light and dark color schemes.
 *
 * @param brandColors Brand color configuration from BrandConfig
 * @param darkTheme Whether to use dark theme (defaults to system)
 * @param content Composable content to be themed
 *
 * Example:
 * ```kotlin
 * EveryTheme(
 *     brandColors = BrandColors(
 *         primary = BrandConfig.PRIMARY_COLOR,
 *         secondary = BrandConfig.SECONDARY_COLOR,
 *         tertiary = BrandConfig.TERTIARY_COLOR
 *     )
 * ) {
 *     // Your app content
 * }
 * ```
 */
@Composable
fun EveryTheme(
    brandColors: BrandColors = BrandColors.default(),
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
)

data class BrandColors(
    val primary: Color,
    val secondary: Color,
    val tertiary: Color
) {
    companion object {
        fun default() = BrandColors(
            primary = BrandConfig.PRIMARY_COLOR,
            secondary = BrandConfig.SECONDARY_COLOR,
            tertiary = BrandConfig.TERTIARY_COLOR
        )
    }
}
```

#### EveryDesign Components

All components follow these principles:
- **Minimal API**: Only essential parameters exposed
- **Sensible Defaults**: Works out of the box
- **Customizable**: Config objects for advanced use
- **Accessible**: WCAG 2.1 AA compliant
- **Documented**: Comprehensive KDocs with examples

```kotlin
/**
 * EveryDesign button component.
 *
 * @param text Button text
 * @param onClick Click handler
 * @param modifier Optional modifier
 * @param style Button style (Filled, Outlined, Text)
 * @param enabled Whether button is enabled
 * @param loading Whether to show loading indicator
 */
@Composable
fun EveryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: EveryButtonStyle = EveryButtonStyle.Filled,
    enabled: Boolean = true,
    loading: Boolean = false
)

enum class EveryButtonStyle {
    Filled, Outlined, Text
}

/**
 * EveryDesign card component.
 *
 * @param modifier Optional modifier
 * @param onClick Optional click handler
 * @param elevation Card elevation
 * @param content Card content
 */
@Composable
fun EveryCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    elevation: EveryCardElevation = EveryCardElevation.Medium,
    content: @Composable ColumnScope.() -> Unit
)

enum class EveryCardElevation {
    None, Low, Medium, High
}

/**
 * EveryDesign text component with typography presets.
 *
 * @param text Text content
 * @param modifier Optional modifier
 * @param style Typography style
 * @param color Optional color override
 * @param maxLines Maximum lines before ellipsis
 */
@Composable
fun EveryText(
    text: String,
    modifier: Modifier = Modifier,
    style: EveryTextStyle = EveryTextStyle.Body,
    color: Color? = null,
    maxLines: Int = Int.MAX_VALUE
)

enum class EveryTextStyle {
    DisplayLarge, DisplayMedium, DisplaySmall,
    HeadlineLarge, HeadlineMedium, HeadlineSmall,
    TitleLarge, TitleMedium, TitleSmall,
    BodyLarge, BodyMedium, BodySmall,
    LabelLarge, LabelMedium, LabelSmall
}

/**
 * EveryDesign image component with loading states.
 *
 * @param url Image URL or local resource path
 * @param contentDescription Accessibility description
 * @param modifier Optional modifier
 * @param contentScale How to scale the image
 * @param placeholder Placeholder while loading
 */
@Composable
fun EveryImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    placeholder: @Composable (() -> Unit)? = null
)

// Additional components: EveryTextField, EveryChip, EveryBadge, 
// EveryBottomSheet, EveryDialog, EverySnackbar
// (Full implementations in design system)
```

### Data Layer

#### ShopifyApiClient (🎯 Extension Point)

```kotlin
/**
 * Shopify Storefront API client.
 * 
 * This is a key extension point for adding custom API calls.
 * All Shopify API interactions go through this client.
 *
 * Example of adding a custom query:
 * ```kotlin
 * suspend fun getProductRecommendations(productId: String): Result<List<Product>> {
 *     val query = """
 *         query {
 *             productRecommendations(productId: "$productId") {
 *                 id
 *                 title
 *                 # ... fields
 *             }
 *         }
 *     """
 *     return executeQuery(query).map { /* parse response */ }
 * }
 * ```
 */
class ShopifyApiClient(
    private val httpClient: HttpClient,
    private val config: ShopifyConfig
) {
    /**
     * Execute a GraphQL query against the Storefront API.
     */
    suspend fun <T> executeQuery(
        query: String,
        variables: Map<String, Any> = emptyMap(),
        parser: (JsonObject) -> T
    ): Result<T>
    
    /**
     * Get collections with products.
     */
    suspend fun getCollections(first: Int = 10): Result<List<Collection>>
    
    /**
     * Get products in a collection.
     */
    suspend fun getProductsByCollection(
        collectionId: String,
        first: Int = 20
    ): Result<List<Product>>
    
    /**
     * Get product details by ID.
     */
    suspend fun getProduct(productId: String): Result<Product>
    
    /**
     * Search products by query.
     */
    suspend fun searchProducts(
        query: String,
        first: Int = 20
    ): Result<List<Product>>
    
    /**
     * Create a new cart.
     */
    suspend fun createCart(items: List<CartLineInput>): Result<Cart>
    
    /**
     * Add items to cart.
     */
    suspend fun addToCart(cartId: String, items: List<CartLineInput>): Result<Cart>
    
    /**
     * Update cart item quantity.
     */
    suspend fun updateCartLine(
        cartId: String,
        lineId: String,
        quantity: Int
    ): Result<Cart>
    
    /**
     * Remove item from cart.
     */
    suspend fun removeFromCart(cartId: String, lineId: String): Result<Cart>
    
    /**
     * Get customer orders (requires authentication).
     */
    suspend fun getCustomerOrders(
        customerAccessToken: String,
        first: Int = 10
    ): Result<List<Order>>
}
```

#### Repository Pattern

```kotlin
/**
 * Product repository interface.
 * 
 * Abstracts data sources (API, cache) from the UI layer.
 */
interface ProductRepository {
    suspend fun getCollections(): Result<List<Collection>>
    suspend fun getProductsByCollection(collectionId: String): Result<List<Product>>
    suspend fun getProduct(productId: String): Result<Product>
    suspend fun searchProducts(query: String): Result<List<Product>>
}

/**
 * Product repository implementation with caching.
 */
class ProductRepositoryImpl(
    private val apiClient: ShopifyApiClient,
    private val cache: LocalCache
) : ProductRepository {
    
    override suspend fun getCollections(): Result<List<Collection>> {
        // Try cache first
        cache.getCollections()?.let { return Result.success(it) }
        
        // Fetch from API
        return apiClient.getCollections().onSuccess { collections ->
            cache.saveCollections(collections)
        }
    }
    
    override suspend fun getProduct(productId: String): Result<Product> {
        // Try cache first
        cache.getProduct(productId)?.let { return Result.success(it) }
        
        // Fetch from API
        return apiClient.getProduct(productId).onSuccess { product ->
            cache.saveProduct(product)
        }
    }
    
    // ... other methods
}
```

### Domain Models

```kotlin
/**
 * Product domain model.
 */
data class Product(
    val id: String,
    val title: String,
    val description: String,
    val vendor: String?,
    val images: List<ProductImage>,
    val variants: List<ProductVariant>,
    val availableForSale: Boolean,
    val tags: List<String>
)

data class ProductImage(
    val id: String,
    val url: String,
    val altText: String?
)

data class ProductVariant(
    val id: String,
    val title: String,
    val price: Money,
    val availableForSale: Boolean,
    val selectedOptions: List<SelectedOption>,
    val image: ProductImage?
)

data class SelectedOption(
    val name: String,
    val value: String
)

data class Money(
    val amount: String,
    val currencyCode: String
) {
    fun formatted(): String = "$currencyCode $amount"
}

/**
 * Collection domain model.
 */
data class Collection(
    val id: String,
    val title: String,
    val description: String?,
    val image: ProductImage?,
    val productsCount: Int
)

/**
 * Cart domain model.
 */
data class Cart(
    val id: String,
    val lines: List<CartLine>,
    val cost: CartCost,
    val checkoutUrl: String
)

data class CartLine(
    val id: String,
    val quantity: Int,
    val merchandise: ProductVariant,
    val cost: CartLineCost
)

data class CartCost(
    val subtotalAmount: Money,
    val totalAmount: Money,
    val totalTaxAmount: Money?
)

data class CartLineCost(
    val totalAmount: Money
)

/**
 * Order domain model.
 */
data class Order(
    val id: String,
    val orderNumber: String,
    val processedAt: String,
    val totalPrice: Money,
    val fulfillmentStatus: FulfillmentStatus,
    val lineItems: List<OrderLineItem>,
    val shippingAddress: Address?
)

enum class FulfillmentStatus {
    FULFILLED, UNFULFILLED, PARTIALLY_FULFILLED
}

data class OrderLineItem(
    val title: String,
    val quantity: Int,
    val variant: ProductVariant?
)

data class Address(
    val address1: String?,
    val address2: String?,
    val city: String?,
    val province: String?,
    val country: String?,
    val zip: String?
)

/**
 * Customer domain model.
 */
data class Customer(
    val id: String,
    val email: String,
    val firstName: String?,
    val lastName: String?,
    val phone: String?
)
```

## Data Models

### GraphQL Query Examples

#### Get Collections

```graphql
query GetCollections($first: Int!) {
  collections(first: $first) {
    edges {
      node {
        id
        title
        description
        image {
          url
          altText
        }
        products {
          edges {
            node {
              id
            }
          }
        }
      }
    }
  }
}
```

#### Get Product Details

```graphql
query GetProduct($id: ID!) {
  product(id: $id) {
    id
    title
    description
    vendor
    availableForSale
    tags
    images(first: 10) {
      edges {
        node {
          id
          url
          altText
        }
      }
    }
    variants(first: 100) {
      edges {
        node {
          id
          title
          availableForSale
          price {
            amount
            currencyCode
          }
          selectedOptions {
            name
            value
          }
          image {
            url
            altText
          }
        }
      }
    }
  }
}
```

#### Create Cart

```graphql
mutation CreateCart($input: CartInput!) {
  cartCreate(input: $input) {
    cart {
      id
      checkoutUrl
      lines(first: 100) {
        edges {
          node {
            id
            quantity
            merchandise {
              ... on ProductVariant {
                id
                title
                price {
                  amount
                  currencyCode
                }
                product {
                  title
                  images(first: 1) {
                    edges {
                      node {
                        url
                      }
                    }
                  }
                }
              }
            }
            cost {
              totalAmount {
                amount
                currencyCode
              }
            }
          }
        }
      }
      cost {
        subtotalAmount {
          amount
          currencyCode
        }
        totalAmount {
          amount
          currencyCode
        }
        totalTaxAmount {
          amount
          currencyCode
        }
      }
    }
  }
}
```

### Local Cache Schema

```kotlin
/**
 * Local cache for offline support.
 * 
 * Uses platform-specific storage (SharedPreferences on Android, UserDefaults on iOS).
 */
interface LocalCache {
    // Collections
    suspend fun saveCollections(collections: List<Collection>)
    suspend fun getCollections(): List<Collection>?
    
    // Products
    suspend fun saveProduct(product: Product)
    suspend fun getProduct(productId: String): Product?
    suspend fun saveProducts(products: List<Product>)
    suspend fun getProducts(): List<Product>?
    
    // Cart
    suspend fun saveCart(cart: Cart)
    suspend fun getCart(): Cart?
    suspend fun clearCart()
    
    // Wishlist
    suspend fun saveWishlist(productIds: List<String>)
    suspend fun getWishlist(): List<String>
    suspend fun addToWishlist(productId: String)
    suspend fun removeFromWishlist(productId: String)
    
    // Customer
    suspend fun saveCustomerToken(token: String)
    suspend fun getCustomerToken(): String?
    suspend fun clearCustomerToken()
    
    // Cache metadata
    suspend fun getLastSyncTime(key: String): Long?
    suspend fun setLastSyncTime(key: String, timestamp: Long)
}
```


## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Property Reflection

After analyzing all acceptance criteria, I've identified the following redundancies to eliminate:

- **1.2** (collection card completeness) and **2.2** (product detail completeness) are similar patterns but apply to different contexts - keep both
- **3.3** (add to cart confirmation) and **15.1** (loading indicators) are both UI feedback but different types - keep both
- **3.4** (cart badge update) and **4.1** (cart display) both relate to cart UI but test different aspects - keep both
- **6.2** (search API call) and **6.3** (search results display) are sequential steps in the same flow - combine into one property
- **15.1** (loading indicator) and **15.2** (error message) are both UI feedback patterns - keep both as they're complementary
- **16.1** (cache products) and **16.3** (display cached data offline) are related but test different aspects - keep both

All properties provide unique validation value and will be kept.

### Correctness Properties

Property 1: Collection card completeness
*For any* collection displayed in the home screen list, the rendered card should contain the collection name, description, and featured image
**Validates: Requirements 1.2**

Property 2: Collection navigation
*For any* collection card in the home screen, tapping the card should navigate to the product list screen filtered by that collection's ID
**Validates: Requirements 1.3**

Property 3: API error handling
*For any* API call that fails (collections, products, cart operations), the system should display an error message with a retry button
**Validates: Requirements 1.5, 15.2, 15.4**

Property 4: Product detail navigation
*For any* product in a product list, tapping the product should navigate to the product detail screen with the correct product ID
**Validates: Requirements 2.1**

Property 5: Product detail completeness
*For any* product displayed on the detail screen, the UI should show product title, description, price, at least one image, and available variants
**Validates: Requirements 2.2**

Property 6: Image gallery for multiple images
*For any* product with more than one image, the product detail screen should display a swipeable image gallery
**Validates: Requirements 2.3**

Property 7: Variant selection updates
*For any* product variant selection, the displayed price and availability status should update to reflect the selected variant
**Validates: Requirements 2.5**

Property 8: Out of stock handling
*For any* product or variant with availableForSale=false, the UI should display an "Out of Stock" indicator and the add to cart button should be disabled
**Validates: Requirements 2.6**

Property 9: Add to cart updates cart state
*For any* product variant added to cart, the cart should contain that variant and the cart badge count should increment
**Validates: Requirements 3.1, 3.4**

Property 10: Add to cart confirmation
*For any* successful add to cart operation, the system should display a confirmation message (snackbar or toast)
**Validates: Requirements 3.3**

Property 11: Duplicate cart item quantity increment
*For any* product variant that already exists in the cart, adding it again should increment the quantity rather than creating a duplicate line item
**Validates: Requirements 3.5**

Property 12: Cart display completeness
*For any* cart with items, each cart line should display product image, title, variant details, price, and quantity
**Validates: Requirements 4.1**

Property 13: Cart totals calculation
*For any* cart, the displayed subtotal should equal the sum of all line item totals, and the total should include taxes
**Validates: Requirements 4.2**

Property 14: Cart quantity update
*For any* cart line item quantity change, the cart should be updated via the API and the new quantity should be reflected in the UI
**Validates: Requirements 4.3**

Property 15: Cart item removal
*For any* cart line item removal, the item should be deleted from the cart and no longer appear in the cart display
**Validates: Requirements 4.4**

Property 16: Checkout navigation
*For any* non-empty cart, tapping the checkout button should navigate to the checkout flow
**Validates: Requirements 5.1**

Property 17: Checkout webview
*For any* cart with a checkout URL, proceeding to payment should open the Shopify checkout URL in a secure webview
**Validates: Requirements 5.5**

Property 18: Search query execution
*For any* search query entered, the system should call the Shopify API with that query and display matching products
**Validates: Requirements 6.2, 6.3**

Property 19: Search result navigation
*For any* product in search results, tapping the product should navigate to the product detail screen
**Validates: Requirements 6.5**

Property 20: Order history display
*For any* authenticated customer with orders, the orders screen should display all orders with order number, date, total price, and status
**Validates: Requirements 7.1, 7.2**

Property 21: Authentication token storage
*For any* successful authentication, the customer access token should be stored securely and persist across app restarts
**Validates: Requirements 8.3**

Property 22: Sign out cleanup
*For any* sign out operation, the stored customer access token and cart data should be cleared from local storage
**Validates: Requirements 8.5**

Property 23: EveryDesign component rendering
*For any* EveryDesign component (EveryButton, EveryCard, EveryText, EveryTextField, EveryImage, EveryChip, EveryBadge, EveryBottomSheet, EveryDialog, EverySnackbar), rendering the component should not throw exceptions
**Validates: Requirements 9.3**

Property 24: Accessibility compliance
*For any* interactive UI element, the touch target should be at least 48dp and color contrast should meet WCAG 2.1 AA standards
**Validates: Requirements 9.4**

Property 25: Tab navigation
*For any* bottom navigation tab, tapping the tab should navigate to the corresponding screen and update the selected tab indicator
**Validates: Requirements 14.2**

Property 26: Back navigation
*For any* screen in the navigation stack (except root screens), the back button should navigate to the previous screen
**Validates: Requirements 14.3**

Property 27: Loading indicators
*For any* asynchronous data loading operation (API calls), a loading indicator should be displayed until the operation completes
**Validates: Requirements 15.1**

Property 28: Product caching
*For any* product loaded from the API, the product data should be cached locally and retrievable without network access
**Validates: Requirements 16.1**

Property 29: Offline data display
*For any* cached data, when the device is offline, the cached data should be displayed with an offline indicator
**Validates: Requirements 16.3**

Property 30: Offline cart queue
*For any* cart operation performed while offline, the operation should be queued and executed when network connectivity is restored
**Validates: Requirements 16.5**

Property 31: Analytics event logging
*For any* key user action (view product, add to cart, checkout, etc.), an analytics event should be logged with relevant context
**Validates: Requirements 17.1**

Property 32: Wishlist add
*For any* product, tapping the wishlist icon should add the product to the wishlist and update the wishlist icon state
**Validates: Requirements 18.1**

Property 33: Wishlist persistence
*For any* wishlist modification (add or remove), the wishlist data should be persisted locally and survive app restarts
**Validates: Requirements 18.5**

Property 34: Public API documentation
*For any* public class, function, or property in the codebase, comprehensive KDoc comments should be present
**Validates: Requirements 20.3**


## Error Handling

### Error Handling Strategy

The template implements comprehensive error handling at multiple layers:

1. **Network Layer**: Ktor client with retry logic and timeout handling
2. **Repository Layer**: Result wrapper for success/failure states
3. **ViewModel Layer**: UI state management with error states
4. **UI Layer**: User-friendly error messages with retry actions

### Result Wrapper

```kotlin
/**
 * Result wrapper for operations that can fail.
 *
 * Provides a type-safe way to handle success and failure cases.
 */
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Exception, val message: String) : Result<Nothing>()
    
    fun isSuccess(): Boolean = this is Success
    fun isError(): Boolean = this is Error
    
    fun getOrNull(): T? = when (this) {
        is Success -> data
        is Error -> null
    }
    
    fun getOrThrow(): T = when (this) {
        is Success -> data
        is Error -> throw exception
    }
    
    inline fun onSuccess(action: (T) -> Unit): Result<T> {
        if (this is Success) action(data)
        return this
    }
    
    inline fun onError(action: (Exception) -> Unit): Result<T> {
        if (this is Error) action(exception)
        return this
    }
    
    inline fun <R> map(transform: (T) -> R): Result<R> = when (this) {
        is Success -> Success(transform(data))
        is Error -> this
    }
}
```

### UI State Pattern

```kotlin
/**
 * UI state for screens with async data loading.
 */
sealed interface UiState<out T> {
    object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String, val retry: () -> Unit) : UiState<Nothing>
}

/**
 * Example ViewModel using UiState.
 */
class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<UiState<Product>>(UiState.Loading)
    val uiState: StateFlow<UiState<Product>> = _uiState.asStateFlow()
    
    fun loadProduct(productId: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            
            repository.getProduct(productId)
                .onSuccess { product ->
                    _uiState.value = UiState.Success(product)
                }
                .onError { exception ->
                    _uiState.value = UiState.Error(
                        message = "Failed to load product: ${exception.message}",
                        retry = { loadProduct(productId) }
                    )
                }
        }
    }
}
```

### Error Types

```kotlin
/**
 * Domain-specific exceptions.
 */
sealed class ShopifyException(message: String) : Exception(message) {
    class NetworkException(message: String) : ShopifyException(message)
    class ApiException(val statusCode: Int, message: String) : ShopifyException(message)
    class ParseException(message: String) : ShopifyException(message)
    class AuthenticationException(message: String) : ShopifyException(message)
    class CartException(message: String) : ShopifyException(message)
}
```

## Testing Strategy

### Dual Testing Approach

The template uses both unit testing and property-based testing:

**Unit Tests**: Verify specific examples, edge cases, and integration points
**Property Tests**: Verify universal properties across all inputs

Together they provide comprehensive coverage: unit tests catch concrete bugs, property tests verify general correctness.

### Unit Testing

**Framework**: Kotlin Test (multiplatform)

**Test Structure**:
```kotlin
class ProductRepositoryTest {
    private lateinit var repository: ProductRepository
    private lateinit var mockApiClient: ShopifyApiClient
    private lateinit var mockCache: LocalCache
    
    @BeforeTest
    fun setup() {
        mockApiClient = MockShopifyApiClient()
        mockCache = MockLocalCache()
        repository = ProductRepositoryImpl(mockApiClient, mockCache)
    }
    
    @Test
    fun `getProduct returns cached product when available`() = runTest {
        // Given
        val productId = "product-123"
        val cachedProduct = Product(id = productId, title = "Test Product", ...)
        mockCache.saveProduct(cachedProduct)
        
        // When
        val result = repository.getProduct(productId)
        
        // Then
        assertTrue(result.isSuccess())
        assertEquals(cachedProduct, result.getOrNull())
        verify(mockApiClient, never()).getProduct(any())
    }
    
    @Test
    fun `getProduct fetches from API when cache miss`() = runTest {
        // Given
        val productId = "product-123"
        val apiProduct = Product(id = productId, title = "API Product", ...)
        mockApiClient.setResponse(apiProduct)
        
        // When
        val result = repository.getProduct(productId)
        
        // Then
        assertTrue(result.isSuccess())
        assertEquals(apiProduct, result.getOrNull())
        verify(mockCache).saveProduct(apiProduct)
    }
}
```

### Property-Based Testing

**Framework**: Kotest Property Testing

**Configuration**: Minimum 100 iterations per property test

**Property Test Structure**:
```kotlin
class CartPropertiesTest : StringSpec({
    
    "Property 11: Adding duplicate cart item increments quantity" {
        checkAll(100, Arb.product(), Arb.positiveInt()) { product, initialQuantity ->
            // Feature: everyshop, Property 11: Duplicate cart item quantity increment
            // Validates: Requirements 3.5
            
            // Given: A cart with a product
            val cart = Cart.empty()
            val variant = product.variants.first()
            cart.addItem(variant, initialQuantity)
            
            // When: Adding the same variant again
            val addQuantity = 1
            cart.addItem(variant, addQuantity)
            
            // Then: Quantity should increment, not duplicate
            val cartLines = cart.lines.filter { it.merchandise.id == variant.id }
            cartLines.size shouldBe 1
            cartLines.first().quantity shouldBe (initialQuantity + addQuantity)
        }
    }
    
    "Property 13: Cart totals calculation" {
        checkAll(100, Arb.list(Arb.cartLine(), 1..10)) { cartLines ->
            // Feature: everyshop, Property 13: Cart totals calculation
            // Validates: Requirements 4.2
            
            // Given: A cart with multiple items
            val cart = Cart(id = "cart-123", lines = cartLines, ...)
            
            // When: Calculating totals
            val expectedSubtotal = cartLines.sumOf { 
                it.cost.totalAmount.amount.toDouble() 
            }
            
            // Then: Subtotal should equal sum of line totals
            cart.cost.subtotalAmount.amount.toDouble() shouldBe expectedSubtotal
        }
    }
    
    "Property 24: Accessibility touch targets" {
        checkAll(100, Arb.interactiveComponent()) { component ->
            // Feature: everyshop, Property 24: Accessibility compliance
            // Validates: Requirements 9.4
            
            // When: Rendering an interactive component
            val size = component.minimumTouchTargetSize()
            
            // Then: Touch target should be at least 48dp
            size.width shouldBeGreaterThanOrEqual 48.dp
            size.height shouldBeGreaterThanOrEqual 48.dp
        }
    }
})

// Custom Arbitraries for domain models
fun Arb.Companion.product() = arbitrary {
    Product(
        id = "product-${it.random.nextInt()}",
        title = Arb.string(10..50).bind(),
        description = Arb.string(50..200).bind(),
        vendor = Arb.string(5..20).bind(),
        images = Arb.list(Arb.productImage(), 1..5).bind(),
        variants = Arb.list(Arb.productVariant(), 1..10).bind(),
        availableForSale = Arb.bool().bind(),
        tags = Arb.list(Arb.string(3..15), 0..5).bind()
    )
}

fun Arb.Companion.cartLine() = arbitrary {
    CartLine(
        id = "line-${it.random.nextInt()}",
        quantity = Arb.int(1..10).bind(),
        merchandise = Arb.productVariant().bind(),
        cost = CartLineCost(
            totalAmount = Arb.money().bind()
        )
    )
}
```

### Test Coverage Goals

- **Unit Test Coverage**: 80%+ for business logic
- **Property Test Coverage**: All correctness properties from design document
- **Integration Tests**: Key user flows (browse → add to cart → checkout)
- **UI Tests**: Critical screens with Compose UI testing

### Testing Commands

```bash
# Run all tests
./gradlew test

# Run tests for specific module
./gradlew :composeApp:test

# Run tests with coverage
./gradlew koverHtmlReport

# Run property tests only
./gradlew test --tests "*PropertiesTest"
```

## Deployment

### Android Deployment

**Build Configuration**:
```kotlin
// composeApp/build.gradle.kts
android {
    defaultConfig {
        applicationId = "io.everytech.everyshop"  // 🎯 CUSTOMIZE THIS
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }
    
    signingConfigs {
        create("release") {
            // Load from keystore.properties
            storeFile = file(keystoreProperties["storeFile"] as String)
            storePassword = keystoreProperties["storePassword"] as String
            keyAlias = keystoreProperties["keyAlias"] as String
            keyPassword = keystoreProperties["keyPassword"] as String
        }
    }
    
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
}
```

**Deployment Script**:
```bash
#!/bin/bash
# scripts/deploy-android.sh

# Build release APK
./gradlew :composeApp:assembleRelease

# Build release AAB for Play Store
./gradlew :composeApp:bundleRelease

# Upload to Play Store (requires fastlane setup)
fastlane android deploy
```

### iOS Deployment

**Build Configuration**:
```swift
// iosApp/Configuration/Config.xcconfig
APP_NAME = EveryShop
BUNDLE_ID = io.everytech.everyshop  // 🎯 CUSTOMIZE THIS
VERSION = 1.0.0
BUILD_NUMBER = 1
```

**Deployment Script**:
```bash
#!/bin/bash
# scripts/deploy-ios.sh

# Build iOS framework
./gradlew :composeApp:linkReleaseFrameworkIosArm64

# Open Xcode for archiving
open iosApp/iosApp.xcodeproj

# Or use fastlane
fastlane ios deploy
```

### Environment Configuration

**Production vs Development**:
```kotlin
// config/Environment.kt
enum class Environment {
    DEVELOPMENT,
    STAGING,
    PRODUCTION;
    
    companion object {
        val current: Environment = when (BuildConfig.BUILD_TYPE) {
            "debug" -> DEVELOPMENT
            "staging" -> STAGING
            else -> PRODUCTION
        }
    }
}

object EnvironmentConfig {
    val apiUrl: String = when (Environment.current) {
        Environment.DEVELOPMENT -> "https://dev-store.myshopify.com"
        Environment.STAGING -> "https://staging-store.myshopify.com"
        Environment.PRODUCTION -> ShopifyConfig.STORE_DOMAIN
    }
    
    val enableLogging: Boolean = Environment.current != Environment.PRODUCTION
    val enableAnalytics: Boolean = Environment.current == Environment.PRODUCTION
}
```

## MCP Integration

### Shopify MCP Server Configuration

The template includes MCP configuration for AI-assisted development:

```json
// .kiro/settings/mcp.json
{
  "mcpServers": {
    "shopify": {
      "command": "npx",
      "args": ["-y", "@modelcontextprotocol/server-shopify"],
      "env": {
        "SHOPIFY_STORE_DOMAIN": "${SHOPIFY_STORE_DOMAIN}",
        "SHOPIFY_STOREFRONT_ACCESS_TOKEN": "${SHOPIFY_STOREFRONT_TOKEN}"
      },
      "disabled": false,
      "autoApprove": [
        "shopify_get_products",
        "shopify_get_collections",
        "shopify_search_products",
        "shopify_get_product"
      ]
    }
  }
}
```

### Available MCP Tools

- `shopify_get_products`: Fetch products from store
- `shopify_get_collections`: Fetch collections
- `shopify_search_products`: Search products by query
- `shopify_get_product`: Get product details by ID
- `shopify_create_cart`: Create a new cart
- `shopify_add_to_cart`: Add items to cart

### Using MCP in Development

AI assistants (Kiro, Claude, Cursor) can use these tools during development:

```
Developer: "Show me the first 5 products in my store"
AI: *uses shopify_get_products MCP tool*
AI: "Here are your products: [list of products with IDs, titles, prices]"

Developer: "Generate a ProductCard component for these products"
AI: *generates component code based on actual product data*
```

## Kiro Hooks

### Automated Development Hooks

```json
// .kiro/hooks/test-on-save.json
{
  "name": "Run Tests on Save",
  "description": "Automatically run unit tests when Kotlin files are saved",
  "trigger": {
    "type": "onFileSave",
    "filePattern": "**/*.kt"
  },
  "action": {
    "type": "executeCommand",
    "command": "./gradlew test --tests '*${fileNameWithoutExtension}Test'"
  },
  "enabled": true
}
```

```json
// .kiro/hooks/validate-api.json
{
  "name": "Validate Shopify API",
  "description": "Test MCP connection when API code changes",
  "trigger": {
    "type": "onFileSave",
    "filePattern": "**/data/api/**/*.kt"
  },
  "action": {
    "type": "sendMessage",
    "message": "Test the Shopify MCP connection by fetching 3 products and verify the API client handles the response correctly"
  },
  "enabled": true
}
```

```json
// .kiro/hooks/check-accessibility.json
{
  "name": "Check Accessibility",
  "description": "Validate accessibility when UI components change",
  "trigger": {
    "type": "onFileSave",
    "filePattern": "**/everydesign/components/**/*.kt"
  },
  "action": {
    "type": "sendMessage",
    "message": "Review the changed component for WCAG 2.1 AA compliance: check touch target sizes (min 48dp), color contrast ratios, and screen reader support"
  },
  "enabled": true
}
```

## Customization Guide

### Quick Customization Checklist

1. **Branding** (5 minutes)
   - Edit `config/BrandConfig.kt`
   - Replace logo in `composeResources/drawable/`
   - Update app name in `strings.xml`

2. **Shopify Credentials** (2 minutes)
   - Add to `local.properties`:
     ```
     shopify.store.domain=your-store.myshopify.com
     shopify.storefront.token=shpat_xxxxx
     ```

3. **Feature Flags** (1 minute)
   - Edit `config/FeatureFlags.kt`
   - Enable/disable wishlist, orders, search, etc.

4. **Analytics** (5 minutes)
   - Implement `analytics/AnalyticsManager.kt`
   - Add Firebase or custom analytics provider

5. **Custom Features** (varies)
   - See `examples/` directory for patterns
   - Extend `ShopifyApiClient` for custom API calls
   - Add screens following existing patterns

### Extension Points

**🎯 Primary Extension Points**:
1. `config/BrandConfig.kt` - Visual branding
2. `config/FeatureFlags.kt` - Feature toggles
3. `data/api/ShopifyApiClient.kt` - Custom API calls
4. `analytics/AnalyticsManager.kt` - Analytics integration
5. `examples/` - Reference implementations

**Common Customizations**:
- Add loyalty points system (see `examples/loyalty-points/`)
- Implement subscription products (see `examples/subscription-products/`)
- Custom product card layouts (see `examples/custom-product-card/`)
- Add product reviews
- Implement referral program
- Add social sharing

## Performance Considerations

### Image Loading
- Use Coil with disk caching
- Implement image size optimization
- Lazy load images in lists

### API Optimization
- Implement request batching
- Use GraphQL query optimization
- Cache aggressively with TTL

### Memory Management
- Clear image cache on low memory
- Limit list pagination size
- Use LazyColumn for long lists

### Network Optimization
- Implement request deduplication
- Use HTTP caching headers
- Compress API responses

## Security Considerations

### API Token Security
- Never commit tokens to version control
- Use BuildConfig for token injection
- Implement token rotation

### Data Storage
- Use encrypted SharedPreferences/Keychain
- Clear sensitive data on logout
- Implement secure webview for checkout

### Network Security
- Use HTTPS only
- Implement certificate pinning
- Validate API responses

## Conclusion

EveryShop provides a production-ready foundation for building Shopify mobile apps. The template balances completeness with simplicity, offering essential e-commerce features while remaining easy to understand and customize.

**Key Strengths**:
- Minimal but complete feature set
- Clear customization points
- Comprehensive documentation
- AI-assisted development support
- Production-ready architecture

**Next Steps**:
1. Review the requirements document
2. Follow the setup guide
3. Customize branding and features
4. Extend with custom functionality
5. Deploy to app stores

The template is designed to get you from zero to a working Shopify mobile app in hours, not weeks.
