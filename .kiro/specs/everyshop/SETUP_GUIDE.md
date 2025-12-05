# EveryShop Setup Guide

This guide walks you through using the EveryShop template to create your own Shopify mobile app.

**What is EveryShop?** A boilerplate template that gives you a production-ready Shopify mobile app in minutes. Clone it, configure your store credentials, customize the design, and ship your app.

## Prerequisites

Before you begin, ensure you have:

- **Node.js** 18+ and npm installed
- **Shopify Partner Account** (free at [partners.shopify.com](https://partners.shopify.com))
- **Development Store** (created through your Partner account)
- **Android Studio** (for Android development)
- **Xcode** (for iOS development, macOS only)
- **Java 11+** installed

## Part 1: Shopify App Setup

### Step 1: Create a Shopify App

The official Shopify CLI will scaffold a complete app structure with authentication and API access built-in.

```bash
# Initialize a new Shopify app
npm init @shopify/app@latest

# Follow the prompts:
# - App name: everyshop-backend
# - Template: Remix (for the admin/backend)
# - Package manager: npm
```

This creates a Shopify app with:
- OAuth authentication flow
- Shopify Admin API access
- Webhook handling
- Session management
- Development server with ngrok tunneling

### Step 2: Configure Your Development Store

```bash
cd everyshop-backend

# Connect to your development store
npm run shopify app config link

# Follow the prompts to select your Partner organization and development store
```

### Step 3: Install the App on Your Store

```bash
# Start the development server
npm run dev

# This will:
# 1. Start the Remix server
# 2. Create an ngrok tunnel
# 3. Open your browser to install the app
# 4. Generate API credentials
```

After installation, you'll have:
- **API Key** (Client ID)
- **API Secret** (Client Secret)
- **Access Token** (for API calls)
- **Storefront Access Token** (for public API access)

### Step 4: Get Your Storefront API Token

1. In your Shopify Admin, go to: **Settings → Apps and sales channels → Develop apps**
2. Click on your app (or create a new one if using the CLI app for admin only)
3. Go to **Configuration** tab
4. Under **Storefront API access scopes**, select these scopes:

**Required Scopes (copy-paste into search or select individually):**
```
unauthenticated_read_product_listings
unauthenticated_read_product_inventory
unauthenticated_read_product_tags
unauthenticated_write_checkouts
unauthenticated_read_checkouts
unauthenticated_read_customers
unauthenticated_write_customers
unauthenticated_read_content
```

**Optional (for advanced features):**
```
unauthenticated_read_selling_plans
unauthenticated_read_product_pickup_locations
unauthenticated_read_metaobjects
```

5. Click **Save**
6. Go to **API credentials** tab
7. Copy the **Storefront API access token** (starts with `shpat_`)

## Part 2: KMP Mobile App Setup

### Step 5: Clone the EveryShop Template

```bash
# Clone the template repository
git clone https://github.com/your-org/everyshop-template.git my-shopify-app
cd my-shopify-app

# Remove the template's git history and start fresh
rm -rf .git
git init
git add .
git commit -m "Initial commit from EveryShop template"
```

### Step 6: Configure API Credentials

Create a `local.properties` file in the project root (this file is gitignored):

```properties
# Shopify Configuration
shopify.store.domain=your-store.myshopify.com
shopify.storefront.token=shpat_xxxxxxxxxxxxxxxxxxxxx
shopify.api.key=your_api_key_from_cli
shopify.api.secret=your_api_secret_from_cli

# Optional: For customer authentication
shopify.multipass.secret=your_multipass_secret

# Optional: Analytics
google.analytics.id=UA-XXXXXXXXX-X
```

### Step 7: Create Configuration Object

Create `composeApp/src/commonMain/kotlin/io/everytech/everyshop/config/ShopifyConfig.kt`:

```kotlin
package io.everytech.everyshop.config

object ShopifyConfig {
    // These will be injected at build time from local.properties
    const val STORE_DOMAIN = BuildConfig.SHOPIFY_STORE_DOMAIN
    const val STOREFRONT_TOKEN = BuildConfig.SHOPIFY_STOREFRONT_TOKEN
    const val API_VERSION = "2024-01"
    
    val storefrontApiUrl: String
        get() = "https://$STORE_DOMAIN/api/$API_VERSION/graphql.json"
}
```

### Step 8: Update Build Configuration

Add to `composeApp/build.gradle.kts`:

```kotlin
android {
    // ... existing config
    
    defaultConfig {
        // ... existing config
        
        // Load from local.properties
        val properties = Properties()
        val localPropertiesFile = rootProject.file("local.properties")
        if (localPropertiesFile.exists()) {
            properties.load(localPropertiesFile.inputStream())
        }
        
        buildConfigField(
            "String",
            "SHOPIFY_STORE_DOMAIN",
            "\"${properties.getProperty("shopify.store.domain", "")}\""
        )
        buildConfigField(
            "String",
            "SHOPIFY_STOREFRONT_TOKEN",
            "\"${properties.getProperty("shopify.storefront.token", "")}\""
        )
    }
    
    buildFeatures {
        buildConfig = true
    }
}
```

## Part 3: MCP Server Setup (AI-Assisted Development)

### Step 9: Configure Shopify MCP Server

The Shopify MCP server enables AI assistants (Kiro, Claude, Cursor) to interact with your Shopify store during development.

Create/update `.kiro/settings/mcp.json`:

```json
{
  "mcpServers": {
    "shopify": {
      "command": "npx",
      "args": ["-y", "@modelcontextprotocol/server-shopify"],
      "env": {
        "SHOPIFY_STORE_DOMAIN": "your-store.myshopify.com",
        "SHOPIFY_STOREFRONT_ACCESS_TOKEN": "shpat_xxxxxxxxxxxxxxxxxxxxx",
        "SHOPIFY_ADMIN_ACCESS_TOKEN": "shpat_xxxxxxxxxxxxxxxxxxxxx"
      },
      "disabled": false,
      "autoApprove": [
        "shopify_get_products",
        "shopify_get_collections",
        "shopify_search_products"
      ]
    }
  }
}
```

### Step 10: Test MCP Connection

In Kiro, you can now use MCP tools:

```
Ask Kiro: "Use the Shopify MCP to fetch my first 10 products"
```

The AI will use the MCP server to query your store and show you the results.

## Part 4: Development Setup

### Step 11: Add Dependencies

Add to `gradle/libs.versions.toml`:

```toml
[versions]
ktor = "2.3.7"
kotlinx-serialization = "1.6.2"
kotlinx-coroutines = "1.7.3"
coil = "3.0.0-alpha01"

[libraries]
# Networking
ktor-client-core = { module = "io.ktor:ktor-client-core", version.ref = "ktor" }
ktor-client-okhttp = { module = "io.ktor:ktor-client-okhttp", version.ref = "ktor" }
ktor-client-darwin = { module = "io.ktor:ktor-client-darwin", version.ref = "ktor" }
ktor-client-content-negotiation = { module = "io.ktor:ktor-client-content-negotiation", version.ref = "ktor" }
ktor-serialization-kotlinx-json = { module = "io.ktor:ktor-serialization-kotlinx-json", version.ref = "ktor" }

# Image loading
coil-compose = { module = "io.coil-kt.coil3:coil-compose", version.ref = "coil" }
coil-network-ktor = { module = "io.coil-kt.coil3:coil-network-ktor", version.ref = "coil" }

# Serialization
kotlinx-serialization-json = { module = "org.jetbrains.kotlinx:kotlinx-serialization-json", version.ref = "kotlinx-serialization" }
```

### Step 12: Setup Test Data

Add sample products to your development store:

1. Go to **Products** in Shopify Admin
2. Click **Add product**
3. Create at least 5 products with:
   - Multiple images
   - Variants (sizes, colors)
   - Detailed descriptions
   - Inventory tracking enabled

4. Create **Collections**:
   - Go to **Products → Collections**
   - Create 2-3 collections (e.g., "Featured", "New Arrivals", "Sale")
   - Add products to collections

## Part 5: Running the App

### Step 13: Run on Android

```bash
# Build and run
./gradlew :composeApp:installDebug

# Or use Android Studio:
# 1. Open project in Android Studio
# 2. Select "composeApp" configuration
# 3. Click Run
```

### Step 14: Run on iOS

```bash
# Open Xcode project
open iosApp/iosApp.xcodeproj

# Or use Android Studio:
# 1. Select "iosApp" configuration
# 2. Choose simulator
# 3. Click Run
```

## Part 6: Kiro Hooks Setup (Optional)

### Step 15: Create Development Hooks

Create `.kiro/hooks/test-on-save.json`:

```json
{
  "name": "Run Tests on Save",
  "description": "Automatically run unit tests when Kotlin files are saved",
  "trigger": {
    "type": "onFileSave",
    "filePattern": "**/*.kt"
  },
  "action": {
    "type": "executeCommand",
    "command": "./gradlew test --tests '*${fileName}*'"
  }
}
```

Create `.kiro/hooks/validate-api.json`:

```json
{
  "name": "Validate Shopify API",
  "description": "Test MCP connection when API code changes",
  "trigger": {
    "type": "onFileSave",
    "filePattern": "**/data/api/**/*.kt"
  },
  "action": {
    "type": "sendMessage",
    "message": "Test the Shopify MCP connection by fetching 3 products"
  }
}
```

## Troubleshooting

### Issue: "Storefront API token invalid"

**Solution:** 
1. Verify the token in Shopify Admin → Apps → Your App → API credentials
2. Ensure the token has the correct scopes enabled
3. Check that `local.properties` has the correct token (starts with `shpat_`)

### Issue: "CORS errors when calling API"

**Solution:**
- The Storefront API should not have CORS issues
- If using Admin API, you need to proxy through your Shopify app backend
- Ensure you're using the correct API endpoint

### Issue: "MCP server not connecting"

**Solution:**
1. Check that Node.js 18+ is installed: `node --version`
2. Verify MCP config in `.kiro/settings/mcp.json`
3. Restart Kiro IDE
4. Check MCP server logs in Kiro output panel

### Issue: "Build fails with missing BuildConfig"

**Solution:**
1. Ensure `local.properties` exists with all required fields
2. Sync Gradle: `./gradlew clean build`
3. Rebuild project in Android Studio

## Next Steps

1. **Review the Design Document**: `.kiro/specs/everyshop/design.md`
2. **Check the Task List**: `.kiro/specs/everyshop/tasks.md`
3. **Start Implementation**: Begin with task 1 in the task list
4. **Use AI Assistance**: Ask Kiro to help implement features using MCP tools

## Additional Resources

- [Shopify App Development Docs](https://shopify.dev/docs/apps)
- [Shopify Storefront API Reference](https://shopify.dev/docs/api/storefront)
- [Kotlin Multiplatform Docs](https://kotlinlang.org/docs/multiplatform.html)
- [Compose Multiplatform Docs](https://www.jetbrains.com/lp/compose-multiplatform/)
- [Model Context Protocol Docs](https://modelcontextprotocol.io/)

## Support

For issues or questions:
1. Check the troubleshooting section above
2. Review Shopify's developer documentation
3. Ask Kiro for help with specific implementation questions
4. Check the project's GitHub issues (if applicable)
