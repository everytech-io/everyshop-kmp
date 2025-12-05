# Implementation Plan

- [x] 1. Set up project configuration and dependencies
  - Update gradle/libs.versions.toml with required dependencies (Ktor, Coil, Kotlinx Serialization)
  - Configure BuildConfig in composeApp/build.gradle.kts to inject Shopify credentials
  - Add ProGuard rules for release builds
  - _Requirements: 13.1, 13.2, 13.3_

- [x] 2. Create configuration layer
  - Create config/BrandConfig.kt with app branding (name, colors, logo)
  - Create config/ShopifyConfig.kt to load credentials from BuildConfig
  - Create config/FeatureFlags.kt for feature toggles
  - _Requirements: 19.2, 20.1_

- [ ] 3. Implement EveryDesign system foundation
  - Create everydesign/theme/EveryTheme.kt with Material 3 theming
  - Create everydesign/theme/Color.kt with brand color system
  - Create everydesign/theme/Typography.kt with type scale
  - Create everydesign/theme/Spacing.kt with spacing scale
  - _Requirements: 9.1, 9.2, 9.5_

- [x] 4. Create EveryDesign core components
  - Create everydesign/components/EveryButton.kt
  - Create everydesign/components/EveryCard.kt
  - Create everydesign/components/EveryText.kt
  - Create everydesign/components/EveryTextField.kt
  - Create everydesign/components/EveryImage.kt with Coil integration
  - Add comprehensive KDocs to all components
  - _Requirements: 9.3, 20.3_

- [x] 5. Create domain models
  - Create domain/model/Product.kt with all product fields
  - Create domain/model/ProductVariant.kt
  - Create domain/model/Collection.kt
  - Create domain/model/Cart.kt and CartLine.kt
  - Create domain/model/Money.kt for price handling
  - _Requirements: 1.2, 2.2, 3.1, 4.1_

- [ ] 6. Implement Shopify API client
  - Create data/api/ShopifyApiClient.kt with Ktor HTTP client
  - Create data/api/GraphQLQueries.kt with query strings
  - Implement getCollections() query
  - Implement getProductsByCollection() query
  - Implement getProduct() query
  - Implement searchProducts() query
  - Add error handling with Result wrapper
  - _Requirements: 1.4, 2.1, 6.2_

- [ ] 7. Create data transfer objects (DTOs)
  - Create data/api/dto/ProductDto.kt for API responses
  - Create data/api/dto/CollectionDto.kt
  - Create data/api/dto/CartDto.kt
  - Add kotlinx.serialization annotations
  - _Requirements: 1.4, 2.1_

- [ ] 8. Implement data mappers
  - Create data/mapper/ProductMapper.kt to convert DTO to domain
  - Create data/mapper/CollectionMapper.kt
  - Create data/mapper/CartMapper.kt
  - _Requirements: 1.2, 2.2_

- [ ] 9. Implement local caching
  - Create data/cache/LocalCache.kt interface
  - Implement platform-specific cache (SharedPreferences/UserDefaults)
  - Add cache for collections, products, cart
  - Implement cache expiration logic
  - _Requirements: 16.1, 16.2_

- [ ] 10. Create repositories
  - Create data/repository/ProductRepository.kt interface
  - Implement ProductRepositoryImpl with API client and cache
  - Create data/repository/CollectionRepository.kt
  - Implement CollectionRepositoryImpl
  - Create data/repository/CartRepository.kt
  - Implement CartRepositoryImpl
  - _Requirements: 1.4, 2.1, 3.2, 4.3_

- [ ] 11. Implement error handling
  - Create util/Result.kt wrapper class
  - Create util/ShopifyException.kt for domain exceptions
  - Create ui/state/UiState.kt sealed interface
  - _Requirements: 15.2, 15.4_

- [ ] 12. Create navigation setup
  - Create ui/navigation/AppNavigation.kt with NavHost
  - Define routes for all screens
  - Implement bottom navigation bar
  - Add deep linking support
  - _Requirements: 14.1, 14.2, 14.3, 14.4_

- [ ] 13. Implement Home screen
  - Create ui/screens/home/HomeScreen.kt
  - Create ui/viewmodel/HomeViewModel.kt
  - Display collections in LazyColumn
  - Show collection name, description, and image
  - Handle loading and error states
  - _Requirements: 1.1, 1.2, 15.1, 15.2_

- [ ] 14. Implement Collection/Product List screen
  - Create ui/screens/product/ProductListScreen.kt
  - Create ui/viewmodel/ProductViewModel.kt
  - Display products in LazyColumn with cards
  - Show product image, title, and price
  - Handle navigation to product detail
  - _Requirements: 1.3, 2.1_

- [ ] 15. Implement Product Detail screen
  - Create ui/screens/product/ProductDetailScreen.kt
  - Display product images in swipeable gallery
  - Show product title, description, price
  - Implement variant selection UI
  - Update price when variant changes
  - Show out of stock indicator
  - Add "Add to Cart" button
  - _Requirements: 2.2, 2.3, 2.4, 2.5, 2.6_

- [ ] 16. Implement cart functionality
  - Implement createCart() in ShopifyApiClient
  - Implement addToCart() mutation
  - Implement updateCartLine() mutation
  - Implement removeFromCart() mutation
  - Handle duplicate items by incrementing quantity
  - _Requirements: 3.1, 3.2, 3.5, 4.3, 4.4_

- [ ] 17. Implement Cart screen
  - Create ui/screens/cart/CartScreen.kt
  - Create ui/viewmodel/CartViewModel.kt
  - Display cart items with image, title, variant, price, quantity
  - Show subtotal, taxes, and total
  - Implement quantity adjustment controls
  - Implement remove item functionality
  - Show empty state when cart is empty
  - Add checkout button
  - _Requirements: 4.1, 4.2, 4.5_

- [ ] 18. Implement cart badge
  - Add cart badge to bottom navigation
  - Update badge count when items added/removed
  - _Requirements: 3.4_

- [ ] 19. Implement checkout flow
  - Create ui/screens/checkout/CheckoutScreen.kt
  - Open Shopify checkout URL in webview
  - Handle checkout completion
  - Show order confirmation
  - _Requirements: 5.1, 5.5, 5.6_

- [ ] 20. Implement Search screen
  - Create ui/screens/search/SearchScreen.kt
  - Create ui/viewmodel/SearchViewModel.kt
  - Implement search input field
  - Call searchProducts() API
  - Display search results
  - Show "No results" message when empty
  - _Requirements: 6.1, 6.2, 6.3, 6.4, 6.5_

- [ ] 21. Implement Profile screen placeholder
  - Create ui/screens/profile/ProfileScreen.kt
  - Show placeholder UI for future features
  - Add sign in/sign out buttons (placeholder)
  - _Requirements: 8.1, 14.1_

- [ ] 22. Add loading indicators
  - Implement loading state in all ViewModels
  - Show CircularProgressIndicator during API calls
  - _Requirements: 15.1_

- [ ] 23. Add error handling UI
  - Create ui/components/ErrorState.kt component
  - Show error messages with retry button
  - Implement offline indicator
  - _Requirements: 15.2, 15.3, 15.4_

- [ ] 24. Implement offline support
  - Queue cart operations when offline
  - Sync queued operations when online
  - Show offline indicator in UI
  - _Requirements: 16.3, 16.4, 16.5_

- [ ] 25. Add snackbar feedback
  - Create EverySnackbar component
  - Show confirmation when item added to cart
  - Show success/error messages
  - _Requirements: 3.3, 15.5_

- [ ] 26. Add TODO comments for customization points
  - Mark BrandConfig with TODO
  - Mark ShopifyApiClient extension points
  - Mark AnalyticsManager integration points
  - _Requirements: 19.1_

- [ ] 27. Create example implementations
  - Create examples/custom-product-card/ directory
  - Add example custom ProductCard component
  - Document how to extend ShopifyApiClient
  - _Requirements: 19.3_

- [ ] 28. Test on Android
  - Build and run on Android emulator
  - Test all screens and navigation
  - Test add to cart flow
  - Test search functionality
  - Verify offline mode works
  - _Requirements: 13.1_

- [ ] 29. Test on iOS
  - Build and run on iOS simulator
  - Repeat all Android test cases
  - Verify platform-specific code works
  - _Requirements: 13.2_

- [ ] 30. Final polish and documentation
  - Update README with actual screenshots
  - Verify all KDocs are complete
  - Test with real Shopify store data
  - Create deployment scripts
  - _Requirements: 12.1, 12.2, 12.3, 20.3_
