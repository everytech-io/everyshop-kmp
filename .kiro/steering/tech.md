# Technology Stack

## Build System

- **Gradle** with Kotlin DSL
- **Kotlin Multiplatform** 2.2.20
- Version catalog: `gradle/libs.versions.toml`

## Core Technologies

### Frameworks
- **Compose Multiplatform** 1.9.1 - UI framework for shared UI code
- **Material 3** - Design system foundation (experimental APIs are acceptable, use `@OptIn(ExperimentalMaterial3Api::class)`)
- **Kotlin Coroutines** - Asynchronous programming
- **Kotlinx Serialization** 1.7.3 - JSON parsing
- **Ktor Client** 3.0.3 - HTTP client for API calls
- **Coil** 3.0.4 - Image loading library

### Architecture Libraries
- **Jetpack Lifecycle** 2.9.5 - ViewModel and lifecycle management
- **Jetpack Navigation Compose** 2.8.0-alpha10 - Navigation
- **StateFlow** - Reactive state management

### Android Specific
- **Activity Compose** 1.11.0
- Compile SDK: 36
- Min SDK: 24

### iOS Specific
- Framework export for Swift interop
- UIKit integration via MainViewController

## Common Commands

### Build Android
```bash
./gradlew :composeApp:assembleDebug
```

### Build iOS
Open `iosApp/iosApp.xcodeproj` in Xcode and build from there, or use IDE run configurations.

### Clean Build
```bash
./gradlew clean
```

### Run Tests
```bash
./gradlew test
```

## Project Configuration

- Package namespace: `io.everytech.everyshop`
- Application ID: `io.everytech.everyshop`
- JVM Target: Java 11

## Development Guidelines

- Experimental Material 3 APIs are acceptable - use `@OptIn(ExperimentalMaterial3Api::class)` annotation
- Use BuildConfig for sensitive configuration (API keys, tokens)
- Store local configuration in `local.properties` (not committed to git)
