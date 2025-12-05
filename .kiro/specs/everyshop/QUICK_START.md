# EveryShop Quick Start

Get up and running with EveryShop in 10 minutes.

## Prerequisites Checklist

- [ ] Node.js 18+ installed
- [ ] Shopify Partner account created
- [ ] Development store created
- [ ] Android Studio or Xcode installed
- [ ] Java 11+ installed

## 5-Step Setup

### 1. Create Shopify App (2 min)

```bash
npm init @shopify/app@latest
# Name: everyshop-backend
# Template: Remix
cd everyshop-backend
npm run dev
```

Install the app when browser opens.

### 2. Get Storefront Token (2 min)

1. Shopify Admin → **Settings → Apps and sales channels → Develop apps**
2. Create app or select existing
3. **Configuration** → Select these **Storefront API** scopes:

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

4. **API credentials** → Copy **Storefront API access token**

### 3. Configure Mobile App (2 min)

Create `local.properties` in project root:

```properties
shopify.store.domain=your-store.myshopify.com
shopify.storefront.token=shpat_xxxxxxxxxxxxxxxxxxxxx
```

### 4. Add Test Data (2 min)

In Shopify Admin:
1. **Products** → Add 3-5 products with images
2. **Collections** → Create 2 collections, add products

### 5. Run the App (2 min)

**Android:**
```bash
./gradlew :composeApp:installDebug
```

**iOS:**
```bash
open iosApp/iosApp.xcodeproj
# Click Run in Xcode
```

## Optional: MCP Setup (AI Development)

Add to `.kiro/settings/mcp.json`:

```json
{
  "mcpServers": {
    "shopify": {
      "command": "npx",
      "args": ["-y", "@modelcontextprotocol/server-shopify"],
      "env": {
        "SHOPIFY_STORE_DOMAIN": "your-store.myshopify.com",
        "SHOPIFY_STOREFRONT_ACCESS_TOKEN": "shpat_xxxxxxxxxxxxxxxxxxxxx"
      }
    }
  }
}
```

Test in Kiro: "Fetch my first 5 products using Shopify MCP"

## What You Get

✅ Full Shopify storefront with product browsing  
✅ Cart management and checkout  
✅ EveryDesign design system (Material 3)  
✅ Cross-platform (Android + iOS)  
✅ AI-assisted development with MCP  
✅ Production-ready architecture  

## Next Steps

1. Review full setup guide: `SETUP_GUIDE.md`
2. Check design document: `design.md`
3. Start implementing: `tasks.md`
4. Customize EveryDesign theme for your brand

## Common Issues

**"Token invalid"** → Check token starts with `shpat_` and has correct scopes  
**"Build fails"** → Ensure `local.properties` exists with both fields  
**"No products showing"** → Add products in Shopify Admin  
**"MCP not working"** → Restart Kiro, check Node.js 18+ installed  

## Resources

- Full Setup Guide: `SETUP_GUIDE.md`
- Shopify Docs: https://shopify.dev/docs/apps
- KMP Docs: https://kotlinlang.org/docs/multiplatform.html
