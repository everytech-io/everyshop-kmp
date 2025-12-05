# Project Structure

## Source Organization

```
composeApp/src/
├── commonMain/          # Shared code for all platforms
├── androidMain/         # Android-specific code
└── iosMain/             # iOS-specific code
```

## Package Structure

All code lives under `io.everytech.everyshop` with the following organization:

**Note:** It's acceptable to use experimental Material 3 APIs. Add `@OptIn(ExperimentalMaterial3Api::class)` annotations where needed.

### `/data` - Data Layer
- **`/data/models`** - Data models and DTOs (App, EverySpecScreen, etc.)
- **`/data/repository`** - Repository interfaces and implementations
  - Pattern: Interface + Impl class (e.g., `AppRepository` + `AppRepositoryImpl`)
  - `ResourceLoader` - Platform-agnostic resource loading utility

### `/ui` - Main Application UI
- **`/ui/screens`** - Screen composables (HomeScreen, MiniAppScreen, etc.)
- **`/ui/viewmodel`** - ViewModels following MVVM pattern
- **`/ui/navigation`** - Navigation setup (AppNavigation)
- **`/ui/components`** - App-specific UI components (BottomNavBar)
- **`/ui/theme`** - App-level theming (Color, Theme, Typography)

### `/everyui` - Design System
Custom design system built on Material 3 with simplified APIs:

- **`/everyui/components`** - Reusable UI components (EveryButton, EveryCard, EveryText)
- **`/everyui/config`** - Component configuration classes
- **`/everyui/theme`** - Theme system (EveryUiTheme, EveryColorScheme)
- **`/everyui/sandbox`** - Development/testing environment for EveryUI

### `/everyspec` - Specification Renderer
- `EverySpecRenderer` - Converts EverySpec JSON models to Compose UI

## Architecture Patterns

### Repository Pattern
- Interface defines contract
- Implementation handles data loading (JSON files, API calls, etc.)
- Uses `Result<T>` for error handling
- Caching at repository level when appropriate

### MVVM Pattern
- ViewModels extend `androidx.lifecycle.ViewModel`
- State exposed via `StateFlow<UiState>`
- Sealed interfaces for UI state (Loading, Success, Error)
- ViewModels initialized with repository dependencies

### Navigation
- Jetpack Navigation Compose
- Routes defined as strings (e.g., "home", "mini_app/{appId}")
- Bottom navigation bar for main tabs
- Conditional UI based on current route

### Component Design (EveryUI)
- Opinionated, simplified APIs wrapping Material 3
- Configuration objects for customization (e.g., `EveryButtonConfig`)
- Enum-based styling (e.g., `EveryButtonStyle.Filled`)
- Comprehensive KDoc documentation with examples
- Preview composables for both light and dark themes

## Resource Files

Located in `composeApp/src/commonMain/composeResources/`:
- **`/drawable`** - Vector graphics
- **`/files`** - JSON data files (apps.json, shopify_*.json)

## Platform-Specific Code

### Android
- `MainActivity.kt` - Entry point
- `Platform.android.kt` - Platform implementations
- `AndroidManifest.xml` - App configuration
- `/res` - Android resources (drawables, mipmaps, values)

### iOS
- `MainViewController.kt` - Compose integration
- `Platform.ios.kt` - Platform implementations
- `/iosApp` - Swift wrapper app with Xcode project
