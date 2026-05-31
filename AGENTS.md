# AGENTS — AI assistant instructions

Purpose
- Short guidance to help AI coding agents be productive in this repository.
- Keep minimal; link to existing docs rather than duplicate them.

Quick actions for agents
- Inspect the repository root for common language files: `package.json`, `pyproject.toml`, `requirements.txt`, `go.mod`, `Cargo.toml`, `Makefile`.
- If none exist, consult [README.md](README.md) and run lightweight detection (see "Detecting stack").
- Do not make large architectural changes without an explicit user request.

Detecting stack and commands
- If `package.json` found: run `npm ci` then `npm test` (or `pnpm install && pnpm test`).
- If `pyproject.toml` or `requirements.txt`: create a venv, install, run `pytest`.
- If Go/Rust/Java: use `go test`, `cargo test`, or `mvn test` respectively.
- If detection is inconclusive, ask the user before running installs or tests.

Where to look first
- [README.md](README.md) for high-level project description.
- Root-level files and any `docs/` or `contributing/` files for conventions.

Agent behavior and boundaries
- Prefer small, focused edits; explain changes in a short commit message.
- Preserve existing code style; run formatters only if config files exist (e.g., `.prettierrc`, `pyproject.toml`, `.editorconfig`).
- When creating or updating agent customization files, follow the "link, don't embed" rule: link to detailed docs instead of copying them.

Suggested next customizations
- Add a `.github/copilot-instructions.md` with short workflow-specific guidance if the project has multiple services or strong conventions.
- Add small skills for common developer tasks (e.g., `test`, `lint`, `deploy`) if requested.

If anything here is incorrect or you want a different focus area, tell me which part to update.

Prompts
- Where to submit: Add your request under this `Prompts` section in `AGENTS.md`, or create a repo-level `.github/copilot-instructions.md` for Copilot-specific guidance. Local editor prompts can be stored at `/home/codespace/.vscode-remote/data/User/prompts`.
- How to format a request: keep prompts short, concrete, and include verification steps. Use the template below.

Goal: Create a complete, production-ready e-commerce platform similar in functionality to Shopify, designed specifically for dropshipping businesses. The platform should support connecting a custom domain, allow me to create and manage my own online store, and integrate directly with supplier marketplaces such as AliExpress for automated product importing, inventory synchronization, pricing updates, order fulfillment, and shipment tracking.

Include the following features:

Store Management

Custom domain support
Professional storefront builder with drag-and-drop editor
Mobile-responsive themes
Homepage, product pages, collection pages, cart, checkout, blog, FAQ, and contact pages
SEO optimization tools
Custom branding (logos, colors, fonts, banners)

Product & Inventory Management

Import products from suppliers
Automatic inventory syncing
Product variants (size, color, etc.)
Product reviews and ratings
Bulk product editing
Automated pricing rules and profit margin settings
Inventory alerts

International Selling

Multi-currency support with automatic currency conversion
Geolocation-based currency display
Multi-language support
International tax and shipping settings
Region-specific pricing

Payments

Integration with major payment providers including Stripe, PayPal, Apple Pay, Google Pay, and credit/debit cards
Secure checkout
Fraud detection
Automatic tax calculations
Refund and chargeback management

Dropshipping Automation

One-click order fulfillment
Automatic forwarding of orders to suppliers
Real-time shipping updates
Supplier performance monitoring
Automated order tracking emails
Multiple supplier support

Customer Features

Customer accounts and order history
Wishlist functionality
Product recommendations
Abandoned cart recovery emails
Loyalty and rewards programs
Discount codes and gift cards
Customer support ticket system
Live chat integration

Marketing Tools

Email marketing campaigns
SMS marketing
Social media integrations
Affiliate program management
Upselling and cross-selling tools
Analytics dashboard
Conversion tracking
A/B testing capabilities
Blog and content marketing tools

Admin Dashboard

Sales analytics and reporting
Revenue, profit, and expense tracking
Customer analytics
Product performance metrics
Exportable reports
Role-based staff permissions

Shipping & Logistics

Real-time shipping rate calculations
Integration with major carriers
Shipment tracking
Shipping label generation
Delivery estimation

Security & Compliance

SSL support
GDPR compliance tools
Data backups
Two-factor authentication
Role-based access controls

Technical Requirements

Modern, fast-loading design
Scalable architecture
Responsive across desktop, tablet, and mobile devices
Clean admin UI comparable to Shopify
Automated workflows wherever possible
Easy onboarding for new store owners

Build the platform as a fully functional SaaS application with both store-owner and customer-facing interfaces. Include all database structures, workflows, APIs, automations, dashboards, and integrations required for a real-world dropshipping business. Design the user experience to be as polished and intuitive as Shopify while remaining customizable and easy to manage.