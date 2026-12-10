# Reusable UI components

## Primary Button
Neutral-styled primary action control used across catalog, search, detail, cart, login, registration, preferences, and anomaly overlays.

- Usage: Use for main actions: 'Add to cart', 'Apply filters', 'Retry', 'Save preferences', 'Proceed', and critical confirmations.
- States: default, hover, focus, active, disabled, error
- Cross-platform notes: Minimum touch target 44x44px. On mobile web, ensure full-width buttons where space is constrained; on desktop, use inline sizing with padding.

## Secondary Button
Less-prominent action control for secondary actions alongside a primary button.

- Usage: Use for actions like 'Cancel', 'Clear filters', 'Back to catalog', 'Modify query'.
- States: default, hover, focus, active, disabled
- Cross-platform notes: Always paired visually with primary button if both are present; order primary then secondary according to locale reading direction.

## Text Input Field
Single-line text input used for search, login, registration, price filters, and preferences controls.

- Usage: Search bar, email/username, password (with masking), numeric price fields, preference names/values.
- States: default, hover, focus, disabled, error
- Cross-platform notes: Use native input controls on mobile browsers; ensure numeric keyboard for price fields via input type=number where supported.

## Search Bar
Prominent text input in the global header for initiating product search, with inline validation for invalid queries.

- Usage: Accessible from catalog, search results, detail, and cart views; persists current query on search results screen.
- States: default, hover, focus, error
- Cross-platform notes: Support clear button icon when query is non-empty. On small screens, may expand into full-width search row in header.

## Product Tile Card
Shared card component representing a product in catalog and search listings, including image, title, price, availability badge, and add-to-cart affordance.

- Usage: Use in SCR-001, SCR-002, SCR-003 for catalog and search results listings; maintain consistent layout for trust and scannability.
- States: default, hover, focus, unavailable, anomaly
- Cross-platform notes: Card is tappable region leading to product detail; ensure add-to-cart control is visually distinct and has its own hit area.

## Availability Badge
Small label indicating whether a product is available, unavailable, or indeterminate.

- Usage: Shown on product tiles, product detail, and cart rows; wording must remain consistent across F-07 surfaces.
- States: available, unavailable, indeterminate, error
- Cross-platform notes: Use concise text like 'Available', 'Unavailable', '[TBD final wording]' per content guidelines; ensure at least 3:1 contrast against surrounding content.

## Price Label
Consistent price text presentation across listing, detail, and cart views.

- Usage: Display base price; any promotions/discounts beyond MVP are [TBD]. Must remain consistent per F-07.
- States: default, changed, indeterminate
- Cross-platform notes: When a price has changed since add-to-cart, show old price in secondary style (strikethrough) and new price in 'changed' state within cart and anomaly overlay.

## Cart Row Item
Row component listing an item in the cart with thumbnail, name, unit price, quantity selector, line total, and availability.

- Usage: Used in SCR-006 cart view; reused for any mini-cart instances if added later.
- States: default, price_changed, unavailable, disabled_for_checkout
- Cross-platform notes: Quantities use stepper control with +/- buttons sized for touch; line totals recalc in real time with polite live-region announcements for screen readers.

## Filter Panel
Panel or drawer containing category and price filters; used across catalog and search views.

- Usage: SCR-004 uses this for category and price filtering; invoked from a filter trigger in catalog and search screens.
- States: default, focus, disabled, error_partial_load
- Cross-platform notes: On mobile, present as full-height slide-over from bottom or side. On desktop, as sidebar; ensure ESC closes and focus is returned to trigger.

## Filter Chip / Active Filter Token
Compact element summarizing active filters for category and price, with optional clear icon.

- Usage: Display near top of product list to indicate active filters; allow individual removal and 'Clear all'.
- States: active, hover, focus, disabled
- Cross-platform notes: Touch target must include clear icon; do not rely solely on small 'x' for removal—entire chip can be clickable where appropriate.

## Paging / Load More Control
Controls for navigating long result lists, either via page numbers or a 'Load more' button ([TBD] exact pattern).

- Usage: Used at bottom of catalog and search results (SCR-001, SCR-002, SCR-003) to support large catalogs per performance/scalability requirements.
- States: default, hover, focus, disabled
- Cross-platform notes: Announce current and total pages to assistive tech; ensure keyboard access for previous/next and page numbers.

## State Template - Empty / Error / Partial
Reusable on-page template for contextual empty states, error states, and partial failures with message and recovery actions.

- Usage: Used in SCR-001, SCR-002, SCR-003, SCR-004, SCR-006, SCR-012, SCR-013 for states like 'no products', 'no results', 'no products match filters', 'service unavailable', 'partial data'.
- States: empty_default, info, warning_partial, error_blocking
- Cross-platform notes: Always include at least one primary or secondary action consistent with PRD: retry, reset filters, navigate elsewhere, or adjust query.

## Add-to-Cart Notification
Non-intrusive overlay/toast or inline message confirming add-to-cart success or failure.

- Usage: Used after add attempts in catalog, search, and product detail (SCR-001, SCR-002, SCR-003, SCR-005, SCR-007).
- States: success, unavailable_at_add, service_error
- Cross-platform notes: Auto-dismiss after 3–5 seconds for success; errors persist until dismissed. Position near bottom on mobile, top-right on desktop for minimal obstruction.

## Global Error View
Full-page error layout when critical services fail and a normal view cannot be rendered (SCR-012).

- Usage: Fallback when catalog or cart cannot load at all; shows clear message and recovery actions per PRD.
- States: critical_error, service_unavailable
- Cross-platform notes: Initial keyboard focus moves to main heading; error summary announced via ARIA live region.

## Anomaly Resolution Overlay
Overlay or banner that appears when a price/availability mismatch is detected across views; presents reconciled, authoritative state (SCR-014).

- Usage: Trigger on cart open or critical transitions when F-07 detects inconsistencies; user must acknowledge updates before proceeding.
- States: warning, blocking, info
- Cross-platform notes: Use modal dialog semantics with focus trap, ESC to close when non-blocking, and explicit confirm for blocking changes.

## Preferences Panel
Panel for authenticated users to view and update shopping preferences such as default sort and filters (SCR-010).

- Usage: Accessed via appropriate nav or account entry; shows current preferences with controls to update and save.
- States: default, focus, save_error, save_success
- Cross-platform notes: Ensure that failing to save preferences does not block navigation; show non-blocking inline error message and preserve existing preferences.

## Preferences Indicator Banner
Inline banner or label indicating that saved preferences (sort, filters) are applied on catalog or search views (SCR-011).

- Usage: Displays current preference-driven sort/filter with control to clear or override; hidden for guests or when no preferences exist.
- States: applied, fallback_default, cleared
- Cross-platform notes: If preference loading fails, show a brief message such as 'Using default view for now' with info styling; ensure this is non-blocking.

## Authentication Form (Login/Registration)
Standardized set of labeled inputs, validation messaging, and actions for guest-friendly login and optional registration (SCR-008, SCR-009).

- Usage: Login: email/username and password. Registration: [TBD] fields like name, email, password, consent. Include free text copy about benefits and optionality.
- States: default, validation_error, success_message
- Cross-platform notes: Support inline field-level error messages and top-level error summary for incorrect credentials or validation issues; never block back navigation to catalog or cart.

## Header Authentication & Cart Strip
Shared header strip exposing login, registration, search, and cart access across commerce views (SCR-015).

- Usage: Present on catalog, search results, product details, cart, preferences, login, and registration screens; consistent placement of logo/home, search, auth entry points, and cart icon with item count.
- States: default, scrolled, high_contrast_theme
- Cross-platform notes: Nav and footer layout specifics are out-of-scope; this component covers only visual treatment of shared strip elements and not their structural layout.
