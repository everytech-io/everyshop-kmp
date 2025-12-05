# EveryShop - Project Story

## Inspiration

While developing the mobile app for my client toys.everyluxe.co, I realized I had the perfect opportunity to create something bigger. With my background in large-scale native mobile apps and Server-Driven UI (SDUI), I saw that Kotlin Multiplatform was the ideal solution for Shopify merchants who need apps across multiple platforms—not just Android and iOS today, but desktop and additional web deployments in the future. Every Shopify store owner faces the same challenge: building a mobile presence from scratch. I wanted to turn my client work into a reusable template that solves cross-platform development once and for all.

## What it does

EveryShop is a production-ready Kotlin Multiplatform template for building native Shopify mobile apps on Android and iOS (with desktop support coming). The standout feature is **automated branding extraction**: using Kiro hooks, developers simply provide their Shopify store URL, and the system automatically scrapes the website to generate a complete Material 3 color scheme and branding configuration. No manual color picking, no design guesswork—instant brand consistency.

The template includes:
- **Complete e-commerce flows**: Product browsing, cart management, variant selection, and checkout
- **EveryDesign system**: Material 3-based design system with 10+ accessible components
- **Automated branding**: Kiro hook that extracts colors from any Shopify store and generates Material 3 themes
- **Shopify MCP integration**: Optional deep integration for developers building complex features—AI assistants can query store data, understand product structures, and generate context-aware code
- **Cross-platform by default**: Single codebase for Android, iOS, and future desktop/web deployments
- **Offline support**: Local caching for seamless browsing

## How we built it

The foundation is **Kotlin Multiplatform 2.2.20** and **Compose Multiplatform 1.9.1**, chosen specifically for their ability to target multiple platforms from a single codebase. Coming from native mobile development, I applied clean architecture principles: UI layer (Compose + ViewModels), Domain layer (business logic), and Data layer (Repository pattern with Ktor-based GraphQL client).

The **automated branding system** was built using Kiro hooks. I created the `extract-shopify-branding` hook that:
1. Takes a Shopify store URL as input
2. Scrapes the website to extract primary, secondary, and accent colors
3. Generates a Material 3 color scheme with proper light/dark mode variants
4. Writes the configuration to `BrandConfig.kt` and `shopify_branding.json`
5. Validates the color contrast for accessibility compliance

For **Shopify integration**, I implemented a GraphQL client that handles collections, products, cart operations, and checkout. The **MCP integration** is optional but powerful—developers building complex features can enable the Shopify MCP server, allowing AI assistants to query their actual store data during development. This means AI can generate code that matches their real product structure, collections, and business logic.

The **EveryDesign system** provides simplified Material 3 components with opinionated defaults, making it easy to build consistent UIs while maintaining the flexibility to customize when needed.

## Challenges we ran into

**Branding extraction accuracy**: Scraping colors from websites is tricky—stores use colors inconsistently across headers, buttons, and backgrounds. I had to implement smart heuristics to identify the "true" brand colors and validate they meet WCAG accessibility standards. Some stores required fallback logic when colors were too similar or had insufficient contrast.

**GraphQL complexity**: The Shopify Storefront API's nested structure required careful response parsing. Handling partial successes, cart expiration, and inventory changes across offline/online states needed robust error handling and state management.

**Cross-platform state persistence**: Managing cart state across Android's SharedPreferences and iOS's UserDefaults while maintaining a clean common API required thoughtful abstraction. The expect/actual mechanism needed to be used judiciously to keep most code shared.

**MCP configuration discoverability**: Making the Shopify MCP integration optional but easy to enable was challenging. I needed to provide clear documentation and steering files so AI assistants could understand when and how to use MCP tools without overwhelming developers who just want the basic template.

**Template vs. product mindset**: Designing for reusability meant every decision had to balance completeness, simplicity, and flexibility. I had to resist over-engineering while ensuring developers had clear extension points.

## Accomplishments that we're proud of

**Automated branding extraction**: This is the killer feature. Developers provide a URL, and Kiro generates a complete, accessible Material 3 theme that matches their store. It transforms hours of design work into seconds.

**Real-world validation**: Building this while developing toys.everyluxe.co meant every feature was battle-tested with a real client. The template isn't theoretical—it's proven in production.

**AI-first development workflow**: The combination of automated branding extraction and optional Shopify MCP integration creates a development experience where AI assistants can understand both the visual brand and the business logic, generating highly contextual code.

**True cross-platform architecture**: Achieving 95%+ code sharing between Android and iOS, with a clear path to desktop and web. Coming from native development, I'm proud of how clean the KMP architecture turned out.

**SDUI background applied**: My experience with Server-Driven UI informed the design system's flexibility—components are designed to be configurable and composable, making future SDUI integration straightforward.

## What we learned

**Automation beats documentation**: The automated branding extraction eliminates an entire category of setup questions. Instead of documenting "how to choose colors," I automated the process. This principle applies broadly—automate what you can, document what you must.

**Client work drives better templates**: Building this alongside toys.everyluxe.co forced me to solve real problems, not hypothetical ones. The constraints of a paying client made the template more practical and production-ready.

**Cross-platform is about architecture, not just code sharing**: KMP's value isn't just sharing code—it's forcing you to think about clean abstractions. The discipline of separating platform-specific concerns made the entire codebase better.

**AI tooling changes template design**: With Kiro and MCP, templates can be more sophisticated because AI can help developers navigate complexity. The Shopify MCP integration would be overwhelming without AI assistance, but with it, it's a superpower.

**SDUI principles apply everywhere**: Even without full SDUI, designing components to be data-driven and configurable creates flexibility. The EveryDesign system's configuration-based approach came directly from SDUI thinking.

## What's next for EveryShop

**Desktop and web targets**: Leverage KMP's full potential by adding Compose for Desktop and Compose for Web, enabling merchants to deploy the same codebase everywhere.

**Enhanced branding extraction**: Extract typography, spacing, and component styles from Shopify themes, not just colors. Generate a complete design system from the store's existing theme.

**SDUI integration**: Add optional Server-Driven UI capabilities, allowing merchants to update app layouts and flows without app store releases—perfect for A/B testing and seasonal campaigns.

**Advanced MCP features**: Expand Shopify MCP integration to support inventory management, order fulfillment, and customer service workflows for merchants building internal tools.

**Template marketplace**: Create a library of pre-built feature modules (loyalty programs, subscriptions, AR product previews) that developers can add to their EveryShop instance.

**Analytics and optimization**: Built-in analytics dashboard showing conversion funnels, cart abandonment, and performance metrics.

**One-click deployment**: Automated CI/CD pipelines and app store submission scripts to get from template to production in hours.

---

## Links

**GitHub Repository:** https://github.com/everytech-io/everyshop-kmp

**Quick Start Guide:** https://github.com/everytech-io/everyshop-kmp/blob/main/.kiro/specs/everyshop/QUICK_START.md

**Setup Guide:** https://github.com/everytech-io/everyshop-kmp/blob/main/.kiro/specs/everyshop/SETUP_GUIDE.md

**Documentation:** https://github.com/everytech-io/everyshop-kmp/blob/main/README.md

---

**Built with ❤️ for the Shopify developer community**
