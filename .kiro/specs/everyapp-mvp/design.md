# Design Document

## Overview

EveryApp MVP is a Kotlin Multiplatform mobile application that demonstrates Server-Driven UI (SDUI) capabilities through a three-tab interface and a Shopify product listing demo. The architecture prioritizes shared code in `commonMain` with minimal platform-specific implementations, leveraging Compose Multiplatform for UI and Material 3 for design consistency.

The core innovation is the **EveryUI design system** - a simplified, opinionated Material 3 wrapper that enables rapid theming with just 3 color inputs while maintaining full customization options. The SDUI renderer interprets JSON definitions and dynamically constructs EveryUI components, enabling app experiences to be defined declaratively without code changes. The Shopify product listing serves as the ultimate test case, proving the platform can handle real-world e-commerce scenarios.

### EveryUI Design System

EveryUI is the opinionated design system built on top of Material 3, optimized for AI-assisted development:

**Key Principles:**
- **Minimal API Surface**: Expose only essential configuration options by default
- **3-Color Theming**: Simplified theming with primary, secondary, and tertiary colors that auto-generate full Material 3 color schemes
- **Full Customization Available**: Advanced users can override with complete Material 3 color schemes
- **Comprehensive KDocs**: All public classes and functions must have proper KDoc documentation
- **Consistent Naming**: All components follow `Every*` naming convention (EveryButton, EveryCard, EveryText, etc.)
- **Configuration Classes**: Component behavior controlled via `Every*Config` classes with sensible defaults

### EveryAppSandbox - Mini-App Container

EveryAppSandbox is the container that hosts mini-apps within the EveryApp platform. It provides:

**Core Features:**
- **Isolated Navigation**: Each mini-app has its own navigation stack
- **Host-Controlled Menu**: A [⋯] menu always visible for exit, reload, settings
- **Smart Back Handling**: Pop within mini-app, exit at root screen
- **SDUI Screen Rendering**: Screens defined via JSON, rendered with EveryUI components

**Visual Layout:**
```
┌─────────────────────────────────────────┐
│  [←]     Mini-App Title           [⋯]  │  ← App Bar
│   ↑              ↑                  ↑   │
│ Mini-app      Mini-app           Host   │
│ (back/close)  (title)          (menu)   │
├─────────────────────────────────────────┤
│                                         │
│         SDUI Content Area               │
│    (EveryUI components rendered)        │
│                                         │
├─────────────────────────────────────────┤
│  [Optional FAB]    [Optional BottomBar] │
└─────────────────────────────────────────┘
```

**Host Menu Options:**
| Action | Description |
|--------|-------------|
| Close | Exit mini-app, return to host |
| Reload | Refresh mini-app from start |
| About | Mini-app info (version, author) |

**Navigation Actions:**
- `PUSH` - Navigate to new screen within mini-app
- `POP` - Go back (at root = exit to host)
- `REPLACE` - Replace current screen
- `POP_TO_ROOT` - Clear stack, go to first screen

## Architecture

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    EveryApp Platform                     │
│                   (Compose Multiplatform)                │
├─────────────────────────────────────────────────────────┤
│                                                          │
│  ┌────────────┐  ┌────────────┐  ┌────────────┐       │
│  │    Home    │  │  My Apps   │  │  Profile   │       │
│  │   Screen   │  │   Screen   │  │   Screen   │       │
│  └─────┬──────┘  └────────────┘  └────────────┘       │
│        │                                                 │
│        │ Launches                                        │
│        ▼                                                 │
│  ┌──────────────────────────────────────┐              │
│  │     Shopify Product Listing App      │              │
│  │         (SDUI Rendered)              │              │
│  └──────────────┬───────────────────────┘              │
│                 │                                        │
│                 │ Uses                                   │
│                 ▼                                        │
│  ┌──────────────────────────────────────┐              │
│  │        SDUI Renderer Engine          │              │
│  │  (JSON → Material 3 Components)      │              │
│  └──────────────┬───────────────────────┘              │
│                 │                                        │
│                 │ Reads                                  │
│                 ▼                                        │
│  ┌──────────────────────────────────────┐              │
│  │      Local JSON Definitions          │              │
│  │   (Product Data + UI Structure)      │              │
│  └──────────────────────────────────────┘              │
│                                                          │
└─────────────────────────────────────────────────────────┘
```

### Module Structure

```
composeApp/
├── src/
│   ├── commonMain/kotlin/io/everytech/every_app/
│   │   ├── everyui/                      # EveryUI Design System
│   │   │   ├── theme/
│   │   │   │   ├── EveryUiTheme.kt      # Main theme wrapper with 3-color input
│   │   │   │   ├── EveryColor.kt        # Color generation utilities
│   │   │   │   ├── EveryTypography.kt   # Typography presets
│   │   │   │   └── EveryColorScheme.kt  # Full customization option
│   │   │   ├── components/
│   │   │   │   ├── EveryButton.kt       # Pre-styled button component
│   │   │   │   ├── EveryCard.kt         # Pre-styled card component
│   │   │   │   ├── EveryText.kt         # Pre-styled text component
│   │   │   │   ├── EveryImage.kt        # Image component with loading states
│   │   │   │   └── EveryTextField.kt    # Input field component
│   │   │   └── config/
│   │   │       ├── EveryButtonConfig.kt # Button configuration (minimal API)
│   │   │       ├── EveryCardConfig.kt   # Card configuration (minimal API)
│   │   │       └── EveryTextConfig.kt   # Text configuration (minimal API)
│   │   ├── ui/
│   │   │   ├── theme/
│   │   │   │   ├── Theme.kt              # Legacy - to be migrated to EveryUI
│   │   │   │   ├── Color.kt              # Legacy - to be migrated to EveryUI
│   │   │   │   └── Typography.kt         # Legacy - to be migrated to EveryUI
│   │   │   ├── screens/
│   │   │   │   ├── HomeScreen.kt         # Home tab
│   │   │   │   ├── MyAppsScreen.kt       # My Apps placeholder
│   │   │   │   ├── ProfileScreen.kt      # Profile placeholder
│   │   │   │   └── AppDetailScreen.kt    # App detail view
│   │   │   ├── navigation/
│   │   │   │   └── AppNavigation.kt      # Navigation setup
│   │   │   └── components/
│   │   │       └── BottomNavBar.kt       # Bottom navigation
│   │   ├── sdui/
│   │   │   ├── SDUIRenderer.kt           # Core SDUI engine
│   │   │   ├── SDUIComponent.kt          # Component models
│   │   │   ├── SDUIParser.kt             # JSON parser
│   │   │   └── components/
│   │   │       ├── SDUIButton.kt         # Button renderer
│   │   │       ├── SDUICard.kt           # Card renderer
│   │   │       ├── SDUIText.kt           # Text renderer
│   │   │       ├── SDUIImage.kt          # Image renderer
│   │   │       ├── SDUIColumn.kt         # Column layout
│   │   │       ├── SDUIRow.kt            # Row layout
│   │   │       └── SDUILazyColumn.kt     # List renderer
│   │   ├── data/
│   │   │   ├── models/
│   │   │   │   ├── App.kt                # App model
│   │   │   │   └── Product.kt            # Product model
│   │   │   └── repository/
│   │   │       ├── AppRepository.kt      # App data access
│   │   │       └── SDUIRepository.kt     # SDUI definition access
│   │   └── App.kt                        # Main app entry
│   ├── androidMain/kotlin/
│   │   └── io/everytech/every_app/
│   │       └── Platform.android.kt       # Android-specific
│   ├── iosMain/kotlin/
│   │   └── io/everytech/every_app/
│   │       └── Platform.ios.kt           # iOS-specific
│   └── commonMain/composeResources/
│       └── files/
│           ├── apps.json                 # App list data
│           └── shopify_products.json     # Product SDUI definition
```

## Components and Interfaces

### EveryUI Components

#### EveryUiTheme

The main theme wrapper that provides simplified 3-color theming with automatic Material 3 color scheme generation.

```kotlin
/**
 * EveryUI theme wrapper that simplifies Material 3 theming.
 * 
 * Provides a simplified theming API with just 3 color inputs that automatically
 * generates a complete Material 3 color scheme. Advanced users can provide a
 * full [EveryColorScheme] for complete customization.
 *
 * @param primaryColor The main brand color used for primary UI elements
 * @param secondaryColor The accent color used for secondary UI elements
 * @param tertiaryColor The tertiary accent color for additional emphasis
 * @param darkTheme Whether to use dark theme. Defaults to system preference
 * @param customColorScheme Optional full color scheme for advanced customization
 * @param content The composable content to be themed
 *
 * Example:
 * ```
 * EveryUiTheme(
 *     primaryColor = Color(0xFF6750A4),
 *     secondaryColor = Color(0xFF625B71),
 *     tertiaryColor = Color(0xFF7D5260)
 * ) {
 *     // Your app content
 * }
 * ```
 */
@Composable
fun EveryUiTheme(
    primaryColor: Color,
    secondaryColor: Color,
    tertiaryColor: Color,
    darkTheme: Boolean = isSystemInDarkTheme(),
    customColorScheme: EveryColorScheme? = null,
    content: @Composable () -> Unit
)
```

#### EveryButton

Pre-styled button component with minimal configuration surface.

```kotlin
/**
 * EveryUI button component with opinionated styling.
 *
 * A simplified button component that wraps Material 3 Button with sensible
 * defaults and minimal configuration options.
 *
 * @param text The button text to display
 * @param onClick Callback invoked when the button is clicked
 * @param modifier Optional modifier for the button
 * @param config Optional configuration for advanced customization
 *
 * Example:
 * ```
 * EveryButton(
 *     text = "Click Me",
 *     onClick = { /* handle click */ }
 * )
 * ```
 */
@Composable
fun EveryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    config: EveryButtonConfig = EveryButtonConfig.Default
)

/**
 * Configuration for EveryButton component.
 *
 * Provides minimal configuration options with sensible defaults.
 * Most users should use [Default] and only customize when needed.
 *
 * @param enabled Whether the button is enabled
 * @param style The button style (Filled, Outlined, Text)
 */
data class EveryButtonConfig(
    val enabled: Boolean = true,
    val style: EveryButtonStyle = EveryButtonStyle.Filled
) {
    companion object {
        /** Default button configuration */
        val Default = EveryButtonConfig()
    }
}

enum class EveryButtonStyle {
    Filled, Outlined, Text
}
```

#### EveryCard

Pre-styled card component for content grouping.

```kotlin
/**
 * EveryUI card component with opinionated styling.
 *
 * A simplified card component that wraps Material 3 Card with sensible
 * defaults for content grouping and elevation.
 *
 * @param modifier Optional modifier for the card
 * @param onClick Optional click handler for the card
 * @param config Optional configuration for advanced customization
 * @param content The composable content inside the card
 *
 * Example:
 * ```
 * EveryCard(
 *     onClick = { /* handle click */ }
 * ) {
 *     EveryText("Card content")
 * }
 * ```
 */
@Composable
fun EveryCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    config: EveryCardConfig = EveryCardConfig.Default,
    content: @Composable ColumnScope.() -> Unit
)

/**
 * Configuration for EveryCard component.
 *
 * @param elevation The card elevation level
 */
data class EveryCardConfig(
    val elevation: EveryCardElevation = EveryCardElevation.Medium
) {
    companion object {
        val Default = EveryCardConfig()
    }
}

enum class EveryCardElevation {
    None, Low, Medium, High
}
```

#### EveryText

Pre-styled text component with typography presets.

```kotlin
/**
 * EveryUI text component with opinionated typography.
 *
 * A simplified text component that wraps Material 3 Text with predefined
 * typography styles for consistency.
 *
 * @param text The text content to display
 * @param modifier Optional modifier for the text
 * @param config Optional configuration for advanced customization
 *
 * Example:
 * ```
 * EveryText(
 *     text = "Hello World",
 *     config = EveryTextConfig(style = EveryTextStyle.Headline)
 * )
 * ```
 */
@Composable
fun EveryText(
    text: String,
    modifier: Modifier = Modifier,
    config: EveryTextConfig = EveryTextConfig.Default
)

/**
 * Configuration for EveryText component.
 *
 * @param style The text style preset
 * @param color Optional text color override
 */
data class EveryTextConfig(
    val style: EveryTextStyle = EveryTextStyle.Body,
    val color: Color? = null
) {
    companion object {
        val Default = EveryTextConfig()
    }
}

enum class EveryTextStyle {
    Display, Headline, Title, Body, Label
}
```

#### EveryColor Utilities

```kotlin
/**
 * Generates a complete Material 3 color scheme from 3 base colors.
 *
 * Takes primary, secondary, and tertiary colors and generates all required
 * Material 3 color tokens including surface, background, error, and their
 * variants for both light and dark themes.
 *
 * @param primary The primary brand color
 * @param secondary The secondary accent color
 * @param tertiary The tertiary accent color
 * @param isDark Whether to generate dark theme colors
 * @return Complete Material 3 ColorScheme
 */
fun generateColorScheme(
    primary: Color,
    secondary: Color,
    tertiary: Color,
    isDark: Boolean
): ColorScheme
```

### SDUI Core Components

#### SDUIComponent (Sealed Interface)

```kotlin
sealed interface SDUIComponent {
    val id: String
    val type: ComponentType
    
    data class Button(
        override val id: String,
        override val type: ComponentType = ComponentType.BUTTON,
        val text: String,
        val action: Action? = null,
        val style: ButtonStyle = ButtonStyle.FILLED
    ) : SDUIComponent
    
    data class Text(
        override val id: String,
        override val type: ComponentType = ComponentType.TEXT,
        val content: String,
        val style: TextStyle = TextStyle.BODY
    ) : SDUIComponent
    
    data class Image(
        override val id: String,
        override val type: ComponentType = ComponentType.IMAGE,
        val url: String,
        val contentDescription: String? = null,
        val aspectRatio: Float? = null
    ) : SDUIComponent
    
    data class Card(
        override val id: String,
        override val type: ComponentType = ComponentType.CARD,
        val children: List<SDUIComponent>,
        val onClick: Action? = null
    ) : SDUIComponent
    
    data class Column(
        override val id: String,
        override val type: ComponentType = ComponentType.COLUMN,
        val children: List<SDUIComponent>,
        val spacing: Int = 8
    ) : SDUIComponent
    
    data class Row(
        override val id: String,
        override val type: ComponentType = ComponentType.ROW,
        val children: List<SDUIComponent>,
        val spacing: Int = 8
    ) : SDUIComponent
    
    data class LazyColumn(
        override val id: String,
        override val type: ComponentType = ComponentType.LAZY_COLUMN,
        val items: List<SDUIComponent>
    ) : SDUIComponent
}

enum class ComponentType {
    BUTTON, TEXT, IMAGE, CARD, COLUMN, ROW, LAZY_COLUMN
}

data class Action(
    val type: ActionType,
    val destination: String? = null,
    val data: Map<String, String>? = null
)

enum class ActionType {
    NAVIGATE, BACK, EXTERNAL_LINK
}
```

#### SDUIRenderer

```kotlin
interface SDUIRenderer {
    @Composable
    fun Render(component: SDUIComponent, onAction: (Action) -> Unit)
}

class DefaultSDUIRenderer : SDUIRenderer {
    @Composable
    override fun Render(component: SDUIComponent, onAction: (Action) -> Unit) {
        when (component) {
            is SDUIComponent.Button -> RenderButton(component, onAction)
            is SDUIComponent.Text -> RenderText(component)
            is SDUIComponent.Image -> RenderImage(component)
            is SDUIComponent.Card -> RenderCard(component, onAction)
            is SDUIComponent.Column -> RenderColumn(component, onAction)
            is SDUIComponent.Row -> RenderRow(component, onAction)
            is SDUIComponent.LazyColumn -> RenderLazyColumn(component, onAction)
        }
    }
}
```

#### SDUIParser

```kotlin
interface SDUIParser {
    fun parse(json: String): SDUIScreen
    fun parseComponent(jsonObject: JsonObject): SDUIComponent
}

data class SDUIScreen(
    val id: String,
    val title: String,
    val components: List<SDUIComponent>
)
```

### Data Models

#### App Model

```kotlin
data class App(
    val id: String,
    val name: String,
    val description: String,
    val icon: String? = null,
    val sduiDefinitionPath: String
)
```

#### Product Model (for Shopify Demo)

```kotlin
data class Product(
    val id: String,
    val title: String,
    val description: String,
    val price: String,
    val imageUrl: String,
    val vendor: String? = null
)
```

### Repository Interfaces

#### AppRepository

```kotlin
interface AppRepository {
    suspend fun getApps(): List<App>
    suspend fun getAppById(id: String): App?
}

class LocalAppRepository : AppRepository {
    override suspend fun getApps(): List<App> {
        // Load from composeResources/files/apps.json
    }
    
    override suspend fun getAppById(id: String): App? {
        // Find app by ID
    }
}
```

#### SDUIRepository

```kotlin
interface SDUIRepository {
    suspend fun getScreenDefinition(path: String): SDUIScreen
}

class LocalSDUIRepository(private val parser: SDUIParser) : SDUIRepository {
    override suspend fun getScreenDefinition(path: String): SDUIScreen {
        // Load JSON from composeResources/files/{path}
        // Parse and return SDUIScreen
    }
}
```

## Data Models

### JSON Schema for SDUI Definitions

#### Shopify Product Listing Example

```json
{
  "id": "shopify_products",
  "title": "Products",
  "components": [
    {
      "id": "product_list",
      "type": "LAZY_COLUMN",
      "items": [
        {
          "id": "product_card_1",
          "type": "CARD",
          "onClick": {
            "type": "NAVIGATE",
            "destination": "product_detail",
            "data": {
              "productId": "1"
            }
          },
          "children": [
            {
              "id": "product_row_1",
              "type": "ROW",
              "spacing": 12,
              "children": [
                {
                  "id": "product_image_1",
                  "type": "IMAGE",
                  "url": "https://cdn.shopify.com/example-product.jpg",
                  "contentDescription": "Product image",
                  "aspectRatio": 1.0
                },
                {
                  "id": "product_info_1",
                  "type": "COLUMN",
                  "spacing": 4,
                  "children": [
                    {
                      "id": "product_title_1",
                      "type": "TEXT",
                      "content": "Premium Wireless Headphones",
                      "style": "TITLE"
                    },
                    {
                      "id": "product_price_1",
                      "type": "TEXT",
                      "content": "$299.99",
                      "style": "HEADLINE"
                    },
                    {
                      "id": "product_desc_1",
                      "type": "TEXT",
                      "content": "High-quality audio with noise cancellation",
                      "style": "BODY"
                    }
                  ]
                }
              ]
            }
          ]
        }
      ]
    }
  ]
}
```

### Apps List JSON

```json
{
  "apps": [
    {
      "id": "shopify_demo",
      "name": "Shopify Products",
      "description": "Browse products from a Shopify store",
      "icon": null,
      "sduiDefinitionPath": "shopify_products.json"
    }
  ]
}
```

## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Acceptance Criteria Testing Prework

1.1 WHEN a user opens the EveryApp Platform THEN the system SHALL display the home tab with at least one example Community App
  Thoughts: This is testing that the home screen loads and displays app data. We can test that when the app launches, the home screen is visible and contains at least one app card.
  Testable: yes - example

1.2 WHEN displaying apps THEN the system SHALL show app name and a brief description for each Community App
  Thoughts: This is about ensuring all apps in the list have required fields displayed. For any list of apps, each rendered app card should contain the name and description.
  Testable: yes - property

1.3 WHEN a user taps on an app card THEN the system SHALL navigate to a detail view showing the app information
  Thoughts: This is testing navigation behavior. For any app in the list, tapping it should navigate to the detail screen.
  Testable: yes - property

1.4 WHEN the home screen loads THEN the system SHALL load app data from a local JSON file or hardcoded list for MVP
  Thoughts: This is testing data loading. We can verify that the repository successfully loads and parses the JSON file.
  Testable: yes - example

2.1 WHEN a user navigates to the My Apps tab THEN the system SHALL display a placeholder screen with "Coming Soon" message
  Thoughts: This is a specific UI state check for the placeholder screen.
  Testable: yes - example

3.1 WHEN a user navigates to the Profile tab THEN the system SHALL display a basic profile screen with placeholder user information
  Thoughts: This is a specific UI state check for the profile screen.
  Testable: yes - example

4.1 WHEN rendering any UI component THEN the system SHALL use Material 3 components from Compose Multiplatform
  Thoughts: This is about implementation approach, not a testable behavior.
  Testable: no

4.3 WHEN displaying components THEN the system SHALL support the following Material 3 components: Button, Card, Text, TextField, TopAppBar, NavigationBar, Icon, Surface, Scaffold, and Image
  Thoughts: This is testing that the SDUI renderer can handle all specified component types. For any valid component type, the renderer should successfully render it.
  Testable: yes - property

5.1 WHEN the EveryApp Platform requests screen definitions THEN the system SHALL load UI structure from local JSON files for MVP
  Thoughts: This is testing file loading functionality. We can verify the repository loads JSON successfully.
  Testable: yes - example

5.2 WHEN rendering a screen THEN the system SHALL interpret the SDUI definition and construct the UI dynamically using Material 3 components
  Thoughts: This is testing the core SDUI rendering. For any valid SDUI definition, the renderer should produce UI without errors.
  Testable: yes - property

5.3 WHEN SDUI data maps to components THEN the system SHALL support Button, Card, Text, Image, Column, Row, and LazyColumn as initial component types
  Thoughts: This is testing component type support. For any of these component types in JSON, the parser should successfully create the corresponding SDUIComponent.
  Testable: yes - property

5.4 WHEN SDUI data is invalid or unavailable THEN the system SHALL display an error state with a user-friendly message
  Thoughts: This is testing error handling. For any invalid JSON or missing file, the system should show an error instead of crashing.
  Testable: yes - property

5.5 WHEN parsing SDUI definitions THEN the system SHALL validate the JSON structure against expected schema
  Thoughts: This is testing JSON validation. For any JSON input, the parser should either succeed or fail with a clear validation error.
  Testable: yes - property

6.1 WHEN the project is initialized THEN the system SHALL include an AGENTS.md file in the root directory
  Thoughts: This is testing file existence, which is a one-time setup check.
  Testable: yes - example

6.3 WHEN AGENTS.md describes components THEN the system SHALL include component properties, required parameters, and SDUI JSON format
  Thoughts: This is about documentation completeness. We can verify the file contains required sections.
  Testable: yes - example

7.1 WHEN the EveryApp Platform is built for Android THEN the system SHALL compile the androidMain source set and run on Android devices with API level 24 or higher
  Thoughts: This is a build and deployment requirement, not a runtime property.
  Testable: no

7.3 WHEN implementing shared UI THEN the system SHALL place Compose Multiplatform UI code in commonMain to ensure consistent appearance across platforms
  Thoughts: This is about code organization, not runtime behavior.
  Testable: no

8.1 WHEN the EveryApp Platform launches THEN the system SHALL display a Material 3 NavigationBar with Home, My Apps, and Profile tabs
  Thoughts: This is testing initial UI state. We can verify the navigation bar is present with three tabs.
  Testable: yes - example

8.2 WHEN a user taps a tab THEN the system SHALL navigate to the corresponding screen and highlight the active tab using Material 3 selected state
  Thoughts: This is testing navigation behavior. For any tab, tapping it should navigate to the correct screen and update the selected state.
  Testable: yes - property

9.1 WHEN a user taps on the Shopify demo app from the home screen THEN the system SHALL load a product listing SDUI definition from a local JSON file
  Thoughts: This is testing the specific Shopify demo flow. We can verify the JSON loads successfully.
  Testable: yes - example

9.2 WHEN the product listing renders THEN the system SHALL display products in a scrollable list using LazyColumn with Material 3 Cards
  Thoughts: This is testing that the SDUI renderer correctly interprets LazyColumn and Card components. For any product list definition, it should render as a scrollable list.
  Testable: yes - property

9.3 WHEN displaying each product THEN the system SHALL show product image, title, price, and description using Material 3 components
  Thoughts: This is testing that product cards contain all required fields. For any product in the list, all fields should be present in the rendered output.
  Testable: yes - property

9.5 WHEN a user taps on a product card THEN the system SHALL navigate to a product detail screen showing expanded information
  Thoughts: This is testing navigation from list to detail. For any product card with a navigation action, tapping should navigate to the detail screen.
  Testable: yes - property

9.6 WHEN the product detail screen is displayed THEN the system SHALL provide a back navigation to return to the product listing
  Thoughts: This is testing back navigation. From any detail screen, back navigation should return to the previous screen.
  Testable: yes - property

9.7 WHEN rendering product images THEN the system SHALL support loading images from URLs or local assets
  Thoughts: This is testing image loading. For any valid image URL or asset path, the Image component should load and display it.
  Testable: yes - property

### Property Reflection

Reviewing all testable properties for redundancy:

- **1.2** (app cards show name and description) and **9.3** (product cards show all fields) are similar but apply to different contexts - keep both
- **1.3** (app card navigation) and **9.5** (product card navigation) are similar but test different navigation flows - keep both
- **4.3** (component support) and **5.3** (component type support) are redundant - **5.3** is more specific about parsing, so we can combine into one property about end-to-end component support
- **5.2** (SDUI rendering) and **9.2** (product list rendering) - **9.2** is a specific case of **5.2**, keep **5.2** as the general property
- **9.6** (back navigation) and **9.5** (forward navigation) are complementary, keep both

**Consolidated Properties:**
- Combine 4.3 and 5.3 into a single property about component type support
- Keep 5.2 as the general rendering property, 9.2 validates it with a specific example

### Correctness Properties

Property 1: App card completeness
*For any* app displayed in the home screen list, the rendered card should contain both the app name and description fields
**Validates: Requirements 1.2**

Property 2: App navigation consistency
*For any* app card in the home screen, tapping the card should navigate to the app detail screen with the correct app information
**Validates: Requirements 1.3**

Property 3: SDUI component type support
*For any* supported component type (Button, Card, Text, Image, Column, Row, LazyColumn), the SDUI parser should successfully parse the JSON definition and the renderer should produce the corresponding UI without errors
**Validates: Requirements 4.3, 5.3**

Property 4: SDUI rendering success
*For any* valid SDUI screen definition, the renderer should interpret the definition and construct UI dynamically without throwing exceptions
**Validates: Requirements 5.2**

Property 5: Invalid SDUI error handling
*For any* invalid or malformed SDUI JSON definition, the system should display an error state instead of crashing
**Validates: Requirements 5.4**

Property 6: JSON schema validation
*For any* JSON input to the SDUI parser, the parser should either successfully validate and parse it or return a clear validation error
**Validates: Requirements 5.5**

Property 7: Tab navigation consistency
*For any* tab in the bottom navigation bar, tapping the tab should navigate to the corresponding screen and update the selected state to highlight that tab
**Validates: Requirements 8.2**

Property 8: Product card completeness
*For any* product in the Shopify demo product list, the rendered card should display the product image, title, price, and description
**Validates: Requirements 9.3**

Property 9: Product navigation flow
*For any* product card with a navigation action, tapping the card should navigate to the product detail screen with the correct product information
**Validates: Requirements 9.5**

Property 10: Back navigation consistency
*For any* detail screen with back navigation, triggering back navigation should return to the previous screen in the navigation stack
**Validates: Requirements 9.6**

Property 11: Image loading support
*For any* valid image URL or local asset path in an Image component, the system should successfully load and display the image
**Validates: Requirements 9.7**

## Error Handling

### Error Categories

1. **SDUI Parsing Errors**
   - Invalid JSON syntax
   - Missing required fields
   - Unknown component types
   - Invalid action types

2. **Resource Loading Errors**
   - Missing JSON files
   - Network errors (future: remote SDUI)
   - Image loading failures

3. **Navigation Errors**
   - Invalid navigation destinations
   - Missing navigation arguments

### Error Handling Strategy

```kotlin
sealed class SDUIError {
    data class ParseError(val message: String, val cause: Throwable? = null) : SDUIError()
    data class ResourceNotFound(val path: String) : SDUIError()
    data class ValidationError(val field: String, val message: String) : SDUIError()
    data class RenderError(val componentId: String, val message: String) : SDUIError()
}

@Composable
fun ErrorScreen(error: SDUIError) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.errorContainer
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Error,
                contentDescription = "Error",
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = when (error) {
                    is SDUIError.ParseError -> "Failed to load app"
                    is SDUIError.ResourceNotFound -> "App not found"
                    is SDUIError.ValidationError -> "Invalid app data"
                    is SDUIError.RenderError -> "Failed to display app"
                },
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = error.toString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onErrorContainer,
                textAlign = TextAlign.Center
            )
        }
    }
}
```

## Testing Strategy

**MVP Approach: Manual Testing Only**

Given the tight timeline (finish tomorrow), automated testing is deferred to post-MVP. The focus is on getting a working app that can be manually tested.

### Manual Testing Checklist

**Android Testing:**
- Launch app on emulator (API 24+)
- Verify three tabs appear and navigate correctly
- Tap Shopify demo app from home screen
- Verify product list displays with images, titles, prices
- Tap a product card and verify detail screen shows
- Test back navigation
- Verify light/dark theme switching

**iOS Testing:**
- Launch app on simulator (iOS 14+)
- Repeat all Android test cases
- Verify iOS-specific gestures work (swipe back)
- Test on physical device if available

### Future Testing (Post-MVP)

Once the MVP is validated, implement:
- Unit tests for SDUI parser and renderer
- Property-based tests using Kotest
- Integration tests for navigation flows
- Automated UI tests for both platforms

## Implementation Notes

### Documentation Requirements

All EveryUI public classes, functions, and properties MUST include comprehensive KDoc documentation:

**Required KDoc Elements:**
- Class/function description explaining purpose and usage
- `@param` tags for all parameters with clear descriptions
- `@return` tag for functions that return values
- Usage examples in code blocks for all public APIs
- `@see` tags for related components when applicable

**Example:**
```kotlin
/**
 * EveryUI button component with opinionated styling.
 *
 * A simplified button component that wraps Material 3 Button with sensible
 * defaults and minimal configuration options.
 *
 * @param text The button text to display
 * @param onClick Callback invoked when the button is clicked
 * @param modifier Optional modifier for the button
 * @param config Optional configuration for advanced customization
 * @see EveryButtonConfig
 *
 * Example:
 * ```
 * EveryButton(
 *     text = "Click Me",
 *     onClick = { /* handle click */ }
 * )
 * ```
 */
@Composable
fun EveryButton(...)
```

### API Design Principles

**Minimal Surface Area:**
- Expose only essential parameters in primary constructors
- Use config classes for advanced customization
- Provide sensible defaults for all optional parameters
- Keep the "happy path" simple (1-2 required parameters)

**Progressive Disclosure:**
- Basic usage should require minimal code
- Advanced features available through config classes
- Full Material 3 customization available when needed

### EveryUI Theme Setup (Replaces Material 3 Theme Setup)

```kotlin
@Composable
fun EveryAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = Color(0xFF6750A4),
            secondary = Color(0xFF625B71),
            tertiary = Color(0xFF7D5260)
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF6750A4),
            secondary = Color(0xFF625B71),
            tertiary = Color(0xFF7D5260)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
```

### Navigation Setup

```kotlin
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = {
            BottomNavBar(navController)
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") { HomeScreen(navController) }
            composable("my_apps") { MyAppsScreen() }
            composable("profile") { ProfileScreen() }
            composable("app_detail/{appId}") { backStackEntry ->
                val appId = backStackEntry.arguments?.getString("appId")
                AppDetailScreen(appId, navController)
            }
            composable("sdui_screen/{screenPath}") { backStackEntry ->
                val screenPath = backStackEntry.arguments?.getString("screenPath")
                SDUIScreen(screenPath, navController)
            }
        }
    }
}
```

### Image Loading

For cross-platform image loading, use Coil for Compose Multiplatform:

```kotlin
// In build.gradle.kts
dependencies {
    commonMainImplementation("io.coil-kt.coil3:coil-compose:3.0.0-alpha01")
    commonMainImplementation("io.coil-kt.coil3:coil-network-ktor:3.0.0-alpha01")
}

// Usage
@Composable
fun SDUIImage(component: SDUIComponent.Image) {
    AsyncImage(
        model = component.url,
        contentDescription = component.contentDescription,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(component.aspectRatio ?: 1f),
        contentScale = ContentScale.Crop
    )
}
```

### Resource Loading

```kotlin
// Load JSON from composeResources
expect class ResourceLoader() {
    suspend fun loadJsonFile(path: String): String
}

// commonMain implementation
class LocalSDUIRepository(
    private val resourceLoader: ResourceLoader,
    private val parser: SDUIParser
) : SDUIRepository {
    override suspend fun getScreenDefinition(path: String): SDUIScreen {
        val json = resourceLoader.loadJsonFile("files/$path")
        return parser.parse(json)
    }
}
```

## Deployment Strategy

### Android

1. Build release APK: `./gradlew :composeApp:assembleRelease`
2. Sign APK with release keystore
3. Upload to Google Play Console for internal testing
4. Progress to closed beta, then open beta
5. Target: External testing track for MVP validation

### iOS

1. Build iOS framework: `./gradlew :composeApp:linkReleaseFrameworkIosArm64`
2. Open iosApp in Xcode
3. Configure signing with Apple Developer account
4. Archive and upload to App Store Connect
5. Create TestFlight build for internal testing
6. Add external testers for MVP validation
7. Target: TestFlight external testing for MVP validation

### MVP Success Criteria

- App launches successfully on both platforms
- Three tabs navigate smoothly
- Shopify product listing loads and displays from JSON
- Product detail navigation works
- Images load from URLs
- No crashes during normal usage
- Passes App Store and Play Store review guidelines

### Post-MVP: CI/CD Pipeline

After MVP validation, implement GitHub Actions workflows for:

**Android CI/CD:**
- Build and test on push/PR
- Generate signed APK
- Upload to Play Store internal testing track
- Automated version bumping

**iOS CI/CD:**
- Build and test on push/PR
- Archive and sign with certificates
- Upload to TestFlight
- Automated version bumping

**Shared:**
- Lint and code quality checks
- Dependency vulnerability scanning
- Release notes generation
