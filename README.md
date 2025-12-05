# EveryShop - Shopify KMP Template

**Build your Shopify mobile app with Kotlin Multiplatform.**

EveryShop is a Kotlin Multiplatform template for creating native Shopify mobile apps for Android and iOS. Built with real-world client work (toys.everyluxe.co), featuring automated branding extraction and AI-assisted development.

## 🚀 What You Get

- ✅ **EveryDesign System**: Material 3 design system with 5 core components
- ✅ **Cross-Platform**: Single codebase for Android and iOS (desktop/web ready)
- ✅ **Shopify Integration**: Storefront API with GraphQL via Ktor
- ✅ **Automated Branding**: Kiro hook extracts colors from any Shopify store
- ✅ **AI-Assisted Development**: Optional MCP integration for complex features
- ✅ **Store-Agnostic**: Works with ANY Shopify store via configuration
- ✅ **Production Foundation**: Clean architecture, error handling, type safety

## ⚡ Quick Start

```bash
# 1. Clone the template
git clone https://github.com/everytech-io/everyshop-kmp.git
cd everyshop-kmp

# 2. Configure your Shopify store
# Create local.properties with your credentials
echo "shopify.store.domain=your-store.myshopify.com" >> local.properties
echo "shopify.storefront.token=your_storefront_access_token" >> local.properties

# 3. (Optional) Auto-extract branding with Kiro
# Provide your store URL and Kiro will generate Material 3 theme

# 4. Run on Android
./gradlew :composeApp:installDebug

# 5. Run on iOS
open iosApp/iosApp.xcodeproj
```

📖 **Full Setup Guide**: [.kiro/specs/everyshop/SETUP_GUIDE.md](.kiro/specs/everyshop/SETUP_GUIDE.md)  
📖 **Build Instructions**: [BUILD_AND_RUN.md](BUILD_AND_RUN.md)

## 🎨 Customization

### Automated Branding (Kiro Hook)

The killer feature: provide your Shopify store URL, and Kiro automatically extracts colors and generates a Material 3 theme:

```bash
# In Kiro IDE, run the extract-shopify-branding hook
# Input: https://your-store.myshopify.com
# Output: Complete Material 3 color scheme with accessibility validation
```

### Manual Branding

Edit `composeApp/src/commonMain/kotlin/io/everytech/everyshop/config/BrandConfig.kt`:

```kotlin
object BrandConfig {
    const val APP_NAME = "EVERYLUXE TOYS"
    val PRIMARY_COLOR = Color(0xFFE91E63)
    val SECONDARY_COLOR = Color(0xFF9C27B0)
    val ACCENT_COLOR = Color(0xFF00BCD4)
}
```

### Store Configuration

All store-specific settings in `local.properties` (never committed):

```properties
shopify.store.domain=toys.everyluxe.co
shopify.storefront.token=your_token_here
```

📖 **Store-Agnostic Architecture**: [.kiro/steering/shopify-integration.md](.kiro/steering/shopify-integration.md)

## 📱 Current Features

### ✅ Implemented
- **Home Screen**: Collection browsing with images
- **Products Screen**: Product grid with search and filtering
- **Product Detail**: Image gallery, variant selection, add to cart
- **Cart Screen**: View cart items (UI ready)
- **Profile Screen**: User profile placeholder
- **EveryDesign Components**: Button, Card, Text, TextField, Image
- **Shopify API Client**: GraphQL queries for products and collections
- **Domain Models**: Product, Collection, Cart, Money
- **ViewModels**: MVVM with StateFlow
- **Store-Agnostic**: Works with any Shopify store via config

### 🚧 In Progress (See [IMPLEMENTATION_STATUS.md](IMPLEMENTATION_STATUS.md))
- Cart management API integration
- Checkout flow
- Order history
- Authentication
- Offline caching
- Search functionality
- Additional EveryDesign components

### 🎯 Developer Experience
- **Automated Branding**: Kiro hook extracts colors from Shopify stores
- **MCP Integration**: Optional AI assistant access to store data
- **Clean Architecture**: UI/Domain/Data separation
- **Type-Safe**: Full Kotlin type safety across platforms
- **Store-Agnostic**: Change stores by updating config only

## 🏗️ Architecture

```
everyshop-kmp/
├── composeApp/
│   ├── src/commonMain/kotlin/io/everytech/everyshop/
│   │   ├── config/                    # 🎯 Store & brand configuration
│   │   │   ├── BrandConfig.kt         # App name, colors
│   │   │   ├── ShopifyConfig.kt       # API credentials
│   │   │   └── FeatureFlags.kt        # Feature toggles
│   │   ├── everydesign/               # Design system
│   │   │   ├── components/            # Button, Card, Text, etc.
│   │   │   └── theme/                 # Material 3 theming
│   │   ├── data/
│   │   │   ├── api/                   # Shopify GraphQL client
│   │   │   ├── repository/            # Repository pattern
│   │   │   └── mapper/                # DTO to domain mapping
│   │   ├── domain/model/              # Product, Collection, Cart
│   │   ├── ui/
│   │   │   ├── screens/               # Home, Products, Detail, Cart
│   │   │   └── viewmodel/             # MVVM with StateFlow
│   │   └── EveryShopApp.kt            # App entry point
│   ├── src/androidMain/               # Android-specific
│   └── src/iosMain/                   # iOS-specific
├── .kiro/
│   ├── specs/everyshop/               # Requirements, design docs
│   ├── hooks/                         # Branding extraction hook
│   └── steering/                      # AI assistant context
└── iosApp/                            # iOS Xcode project
```

## 🛠️ Tech Stack

- **Kotlin Multiplatform** 2.2.20 - Cross-platform code sharing
- **Compose Multiplatform** 1.9.1 - Declarative UI
- **Material 3** - Design system foundation
- **Ktor** 3.0.2 - HTTP client for GraphQL
- **Kotlinx Serialization** 1.7.3 - JSON parsing
- **Kotlinx Coroutines** 1.8.1 - Async programming
- **Coil** 3.0.4 - Image loading
- **Jetpack Lifecycle** 2.9.5 - ViewModel & state
- **Jetpack Navigation** 2.8.0-alpha10 - Navigation
- **Shopify Storefront API** - GraphQL e-commerce API
- **Kiro IDE** - AI-assisted development
- **Model Context Protocol** - Optional AI integration

## 📚 Documentation

- [Build & Run Guide](BUILD_AND_RUN.md) - How to build and run the app
- [Implementation Status](IMPLEMENTATION_STATUS.md) - What's done, what's next
- [Quick Start](.kiro/specs/everyshop/QUICK_START.md) - Fast setup
- [Setup Guide](.kiro/specs/everyshop/SETUP_GUIDE.md) - Detailed instructions
- [Requirements](.kiro/specs/everyshop/requirements.md) - Full specification
- [Design Document](.kiro/specs/everyshop/design.md) - Technical design
- [Shopify Integration](.kiro/steering/shopify-integration.md) - Store-agnostic architecture
- [Project Story](PROJECT_DETAILS_KIROWEEN.md) - Kiroween hackathon submission

## 🎯 Roadmap

### Phase 1: Core E-commerce (Current)
- [x] Product browsing and collections
- [x] Product detail with variants
- [x] EveryDesign system foundation
- [ ] Cart management (API integration)
- [ ] Checkout flow
- [ ] Search functionality

### Phase 2: Enhanced Features
- [ ] Order history
- [ ] Authentication (Shopify Multipass)
- [ ] Offline caching
- [ ] Wishlist
- [ ] Product reviews

### Phase 3: Platform Expansion
- [ ] Compose for Desktop support
- [ ] Compose for Web deployment
- [ ] Enhanced branding extraction (typography, spacing)
- [ ] SDUI integration

### Phase 4: Advanced
- [ ] Payment gateway integration
- [ ] Social login
- [ ] Push notifications
- [ ] Analytics dashboard
- [ ] Template marketplace

## 🤝 Contributing

This template was built for the Kiroween hackathon. Contributions welcome:

1. Fork the repo
2. Create a feature branch
3. Make your changes
4. Submit a PR

## 📄 License

MIT License - use this template for any project, commercial or personal.

## 🆘 Support

- **Issues**: Open a GitHub issue
- **Documentation**: Check [IMPLEMENTATION_STATUS.md](IMPLEMENTATION_STATUS.md)
- **AI Help**: Use Kiro with MCP for context-aware assistance

---

## 🏆 Built for Kiroween Hackathon

This project was created for the Kiroween hackathon, showcasing:
- **Real-world validation**: Built alongside toys.everyluxe.co client work
- **AI-first development**: Automated branding extraction with Kiro hooks
- **Cross-platform architecture**: KMP with SDUI background applied
- **Store-agnostic design**: Works with ANY Shopify store

**Built with ❤️ for the Shopify developer community**

Start building: [Quick Start](.kiro/specs/everyshop/QUICK_START.md) | [Project Story](PROJECT_DETAILS_KIROWEEN.md)
