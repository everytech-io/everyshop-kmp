# Implementation Plan

- [x] 1. Set up Material 3 theme and core app structure
  - Create Material 3 theme with light/dark color schemes in `commonMain/ui/theme/`
  - Set up Typography and Color definitions
  - Create main App.kt with MaterialTheme wrapper
  - Configure Scaffold with bottom navigation
  - _Requirements: 4.1, 4.2, 4.4_

- [ ] 1.1. Create EveryUI design system foundation
  - Create `everyui/theme/EveryUiTheme.kt` with 3-color input API
  - Create `everyui/theme/EveryColor.kt` with color generation utilities
  - Create `everyui/theme/EveryColorScheme.kt` for full customization
  - Add comprehensive KDocs to all public classes and functions
  - Implement `generateColorScheme()` function for automatic Material 3 palette generation
  - _Requirements: 4.1, 4.2, 4.4_

- [ ] 1.2. Create EveryUI core components
  - Create `everyui/components/EveryButton.kt` with minimal API surface
  - Create `everyui/components/EveryCard.kt` with minimal API surface
  - Create `everyui/components/EveryText.kt` with minimal API surface
  - Create `everyui/config/EveryButtonConfig.kt` with sensible defaults
  - Create `everyui/config/EveryCardConfig.kt` with sensible defaults
  - Create `everyui/config/EveryTextConfig.kt` with sensible defaults
  - Add comprehensive KDocs to all public classes and functions
  - _Requirements: 4.1, 4.3, 4.5_

- [ ] 1.3. Migrate app to use EveryUI
  - Update App.kt to use EveryUiTheme instead of MaterialTheme
  - Update all screens to use EveryButton, EveryCard, EveryText
  - Update BottomNavBar to use EveryUI components
  - Test theme switching with 3-color input
  - _Requirements: 4.1, 4.2, 4.4_

- [x] 2. Implement bottom navigation and three-tab structure
  - Create BottomNavBar component with Material 3 NavigationBar
  - Add three tabs: Home (home icon), My Apps (add icon), Profile (person icon)
  - Set up Compose Navigation with NavHost
  - Configure navigation routes for home, my_apps, profile
  - Implement tab selection state management
  - _Requirements: 8.1, 8.2, 8.3, 8.4, 8.5_

- [x] 3. Create placeholder screens for My Apps and Profile
  - Implement MyAppsScreen with "Coming Soon" message and description
  - Implement ProfileScreen with mock user avatar, username, and basic info
  - Use Material 3 components (Card, Text, Icon) for layout
  - _Requirements: 2.1, 2.2, 2.3, 3.1, 3.2, 3.3_

- [ ] 4. Implement EveryAppSandbox and screen components
  - Create `EveryAppSandbox` composable with navigation container
  - Create `EveryAppBar` with back button and host menu [⋯]
  - Create `EveryAppMenu` dropdown with Close, Reload, About options
  - Create `EveryNavController` interface for mini-app navigation
  - Implement smart back handling (pop within app, exit at root)
  - Add comprehensive KDocs to all public APIs
  - _Requirements: 5.2, 5.6, 9.5, 9.6_

- [ ] 4.1. Implement data models for SDUI
  - Create App data class (id, name, description, icon, sduiDefinitionPath)
  - Create SDUIScreen data class (id, title, appBar, content, fab, bottomBar)
  - Create SDUIComponent sealed interface (Button, Text, Image, Card, Column, Row, LazyColumn)
  - Create EveryNavAction sealed class (Push, Pop, Replace, PopToRoot, ExitApp)
  - Add comprehensive KDocs to all models
  - _Requirements: 1.1, 1.2, 5.3_

- [ ] 4.2. Create mock data for testing
  - Create MockAppRepository with sample mini-apps
  - Create mock SDUI screen definitions for Shopify demo
  - Include product list screen and product detail screen
  - Test rendering with EveryAppSandbox
  - _Requirements: 1.4, 9.1, 9.4_

- [ ] 5. Create JSON data files
  - Create `composeResources/files/apps.json` with Shopify demo app entry
  - Create `composeResources/files/shopify_products.json` with product listing SDUI definition
  - Include at least 5 mock products with images, titles, prices, descriptions
  - Define product detail screen SDUI definition
  - _Requirements: 1.4, 5.1, 9.1, 9.4_

- [ ] 6. Implement SDUI parser
  - Create SDUIParser interface with parse() and parseComponent() methods
  - Implement JSON parsing using kotlinx.serialization
  - Add support for all component types: Button, Text, Image, Card, Column, Row, LazyColumn
  - Implement Action parsing for navigation
  - Add error handling for invalid JSON with clear error messages
  - Implement JSON schema validation
  - _Requirements: 5.3, 5.4, 5.5_

- [ ] 7. Implement SDUI renderer core
  - Create SDUIRenderer interface with Render() composable function
  - Implement DefaultSDUIRenderer with component type switching
  - Create RenderButton() composable mapping to Material 3 Button
  - Create RenderText() composable mapping to Material 3 Text with style support
  - Create RenderCard() composable mapping to Material 3 Card
  - Create RenderColumn() composable with spacing support
  - Create RenderRow() composable with spacing support
  - _Requirements: 5.2, 5.3, 4.3_

- [ ] 8. Add image loading support
  - Add Coil dependency for Compose Multiplatform
  - Implement RenderImage() composable using AsyncImage
  - Support URL loading and aspect ratio
  - Add placeholder and error states for images
  - _Requirements: 4.3, 9.7_

- [ ] 9. Implement LazyColumn renderer for product lists
  - Create RenderLazyColumn() composable
  - Map items to individual component renders
  - Add proper spacing and padding
  - Ensure smooth scrolling performance
  - _Requirements: 5.3, 9.2_

- [ ] 10. Implement Home screen with app list
  - Create HomeScreen composable
  - Load apps from AppRepository
  - Display apps in a list using LazyColumn
  - Show app name and description in Material 3 Cards
  - Add click handlers to navigate to app detail
  - Handle loading and error states
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 1.5_

- [ ] 11. Implement App Detail screen
  - Create AppDetailScreen composable
  - Load app by ID from repository
  - Display app information (name, description)
  - Add "Launch App" button to load SDUI screen
  - Implement navigation to SDUI screen with screenPath parameter
  - Add back navigation
  - _Requirements: 1.3_

- [ ] 12. Implement SDUI screen container
  - Create SDUIScreen composable that takes screenPath parameter
  - Load SDUI definition from SDUIRepository
  - Pass definition to SDUIRenderer
  - Implement action handler for navigation (NAVIGATE, BACK)
  - Add TopAppBar with back button
  - Handle loading and error states with ErrorScreen
  - _Requirements: 5.2, 5.4, 9.1_

- [ ] 13. Implement product detail navigation
  - Add navigation route for product detail screen
  - Parse productId from navigation arguments
  - Create product detail SDUI definition in JSON
  - Implement navigation action handling in SDUIRenderer
  - Test navigation from product list to detail and back
  - _Requirements: 9.5, 9.6, 5.6_

- [ ] 14. Add resource loading for both platforms
  - Create expect/actual ResourceLoader for loading JSON files
  - Implement androidMain ResourceLoader using context.assets
  - Implement iosMain ResourceLoader using NSBundle
  - Wire ResourceLoader into repositories
  - _Requirements: 7.3, 7.4, 7.5_

- [ ] 15. Polish UI and fix any visual issues
  - Ensure consistent spacing and padding across screens
  - Verify Material 3 theme applies correctly
  - Test light and dark mode
  - Fix any layout issues on different screen sizes
  - Ensure images display correctly with proper aspect ratios
  - _Requirements: 4.2, 4.4, 4.5_

- [ ] 16. Test on Android
  - Build and run on Android emulator (API 24+)
  - Verify all three tabs work
  - Test Shopify demo app flow end-to-end
  - Test product list scrolling and image loading
  - Test product detail navigation
  - Verify back navigation works
  - Test light/dark theme switching
  - _Requirements: 7.1, 7.6_

- [ ] 17. Test on iOS
  - Build and run on iOS simulator (iOS 14+)
  - Repeat all Android test cases
  - Verify iOS-specific navigation gestures
  - Test on physical device if available
  - _Requirements: 7.2, 7.6_

- [ ] 18. Create AGENTS.md documentation
  - Document all supported Material 3 components
  - Include SDUI JSON format for each component type
  - Add examples for Button, Text, Image, Card, Column, Row, LazyColumn
  - Document Action types and navigation
  - Add Shopify demo as a complete example
  - Include component properties and required parameters
  - Add changelog section
  - _Requirements: 6.1, 6.2, 6.3, 6.4, 6.5_

- [ ] 19. Prepare for deployment
  - Update app name and package identifiers
  - Add app icons for Android and iOS
  - Configure signing for Android release build
  - Configure signing and provisioning for iOS
  - Test release builds on both platforms
  - _Requirements: 7.1, 7.2_

- [ ] 20. Final checkpoint - Verify MVP is complete
  - Ensure all tests pass, ask the user if questions arise
  - Verify Shopify product listing works end-to-end
  - Confirm app is ready for TestFlight/Play Store submission
