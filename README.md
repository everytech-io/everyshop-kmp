# EveryShop - Shopify Mobile App Template

**Build your Shopify mobile app in hours, not weeks.**

EveryShop is a production-ready Kotlin Multiplatform template for creating beautiful, native Shopify mobile apps for Android and iOS. Clone it, configure your store, customize the design, and ship.

## 🚀 What You Get

- ✅ **Complete E-commerce Flow**: Product browsing, cart, checkout, orders
- ✅ **EveryDesign System**: Beautiful Material 3 design system with easy theming
- ✅ **Cross-Platform**: Single codebase for Android and iOS
- ✅ **Shopify Integration**: Official Shopify CLI setup with Storefront API
- ✅ **AI-Assisted Development**: MCP integration for Kiro, Claude, Cursor
- ✅ **Production Ready**: Authentication, error handling, offline support
- ✅ **Fully Documented**: Setup guides, architecture docs, customization examples

## ⚡ Quick Start

Get your app running in 10 minutes:

```bash
# 1. Clone the template
git clone https://github.com/your-org/everyshop-template.git my-store-app
cd my-store-app

# 2. Set up Shopify backend
npm init @shopify/app@latest
# Follow prompts, then: npm run dev

# 3. Configure mobile app
# Create local.properties with your Shopify credentials
echo "shopify.store.domain=your-store.myshopify.com" >> local.properties
echo "shopify.storefront.token=shpat_xxxxx" >> local.properties

# 4. Run on Android
./gradlew :composeApp:installDebug

# 5. Run on iOS
open iosApp/iosApp.xcodeproj
```

📖 **Full Setup Guide**: [.kiro/specs/everyshop/SETUP_GUIDE.md](.kiro/specs/everyshop/SETUP_GUIDE.md)

## 🎨 Customization

### Rebrand in 5 Minutes

Edit `composeApp/src/commonMain/kotlin/config/BrandConfig.kt`:

```kotlin
object BrandConfig {
    const val APP_NAME = "My Store"
    val PRIMARY_COLOR = Color(0xFF6750A4)
    val SECONDARY_COLOR = Color(0xFF625B71)
    const val LOGO_PATH = "drawable/my_logo.xml"
}
```

### Extend Features

The template is designed for easy extension:

- **Add custom screens**: Follow the pattern in `ui/screens/`
- **Modify API calls**: Extend `data/api/ShopifyApiClient.kt`
- **Custom components**: Use EveryDesign components in `everydesign/components/`
- **Add analytics**: Hook into `analytics/AnalyticsManager.kt`

📖 **Architecture Guide**: [.kiro/specs/everyshop/ARCHITECTURE.md](.kiro/specs/everyshop/ARCHITECTURE.md)

## 📱 Features

### Core E-commerce
- Product browsing with collections
- Product detail with image gallery
- Variant selection (size, color, etc.)
- Shopping cart management
- Checkout flow
- Order history
- Product search
- Wishlist

### Developer Experience
- **MCP Integration**: AI assistants can query your Shopify store during development
- **Kiro Hooks**: Auto-run tests on file save, validate API changes
- **Hot Reload**: See changes instantly during development
- **Type-Safe**: Full Kotlin type safety across platforms

### Production Features
- Authentication (Shopify Multipass)
- Offline support with caching
- Error handling and retry logic
- Loading states and animations
- Analytics integration
- Push notifications (ready to configure)

## 🏗️ Architecture

```
EveryShop Template
├── composeApp/                 # Shared KMP code
│   ├── src/commonMain/
│   │   ├── everydesign/       # Design system
│   │   ├── data/              # Repositories, API clients
│   │   ├── ui/                # Screens, ViewModels
│   │   └── config/            # Configuration (customize here!)
│   ├── src/androidMain/       # Android-specific
│   └── src/iosMain/           # iOS-specific
├── .kiro/
│   ├── specs/everyshop/       # Full specification
│   ├── hooks/                 # Development automation
│   └── steering/              # AI assistant context
└── shopify-backend/           # Shopify CLI app (created separately)
```

## 🛠️ Tech Stack

- **Kotlin Multiplatform** 2.2.20
- **Compose Multiplatform** 1.9.1
- **Material 3** Design System
- **Ktor** for networking
- **Kotlinx Serialization** for JSON
- **Coil** for image loading
- **Shopify Storefront API** via GraphQL

## 📚 Documentation

- [Quick Start](.kiro/specs/everyshop/QUICK_START.md) - 10-minute setup
- [Setup Guide](.kiro/specs/everyshop/SETUP_GUIDE.md) - Detailed setup instructions
- [Architecture](.kiro/specs/everyshop/ARCHITECTURE.md) - Codebase structure
- [Theming Guide](.kiro/specs/everyshop/THEMING.md) - Customize EveryDesign
- [Requirements](.kiro/specs/everyshop/requirements.md) - Full specification
- [Design Document](.kiro/specs/everyshop/design.md) - Technical design

## 🤝 Contributing

This is a template repository. To contribute:

1. Fork the repo
2. Create a feature branch
3. Make your changes
4. Submit a PR with a clear description

## 📄 License

MIT License - use this template for any project, commercial or personal.

## 🆘 Support

- **Issues**: Check [SETUP_GUIDE.md](.kiro/specs/everyshop/SETUP_GUIDE.md) troubleshooting section
- **Questions**: Open a GitHub issue
- **AI Help**: Ask Kiro, Claude, or Cursor - they have full context via MCP

## 🎯 Roadmap

- [ ] Payment gateway integration (Stripe, PayPal)
- [ ] Social login (Google, Apple)
- [ ] Product reviews and ratings
- [ ] Push notifications
- [ ] Deep linking
- [ ] App store deployment scripts

---

**Built with ❤️ for the Shopify developer community**

Start building your Shopify mobile app today: [Get Started](.kiro/specs/everyshop/QUICK_START.md)
