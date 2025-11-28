# Technology Stack

## Build System

- **Gradle** with Kotlin DSL
- **Kotlin Multiplatform** 2.2.20
- Version catalog: `gradle/libs.versions.toml`

## Core Technologies

### Frameworks
- **Compose Multiplatform** 1.9.1 - UI framework for shared UI code
- **Material 3** - Design system foundation
- **Kotlin Coroutines** - Asynchronous programming
- **Kotlinx Serialization** 1.7.3 - JSON parsing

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

- Package namespace: `io.everytech.every_app`
- Application ID: `io.everytech.every_app`
- JVM Target: Java 11
