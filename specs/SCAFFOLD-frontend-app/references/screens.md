# Screens

## Catalog Landing & Default Browse [Web + Responsive Mobile]
Combined landing and core browse screen that displays the default catalog list for all users, with integrated section navigation, search access, filters access, and robust empty/error states.

- Category: [Web + Responsive Mobile]
- Key elements: Global header with logo, navigation, optional login/registration entry points, and cart icon with item counter, Visible search input in header, Default product list using shared product tile component (image, name, price, availability badge) with paging or load-more control [TBD pattern], Catalog section navigation (e.g., tabs/side-nav/segmented control) [TBD pattern], Global price and availability indicators using shared F-07 patterns, Loading state for catalog data, Empty state for no products available with clear message and at least one recovery action (navigate to another section, retry), Error state for catalog service failure with retry and navigation options, Footer with basic site links [TBD]
- Associated flows: Landing on catalog as guest, Landing on catalog after authentication, Default browsing of catalog, Navigating to catalog sections, Initiating search from header, Accessing filters from catalog view, Adding items to cart from listing, Handling no-products and error scenarios on initial load

## Catalog Section Browse [Web + Responsive Mobile]
Section-focused browse view that reuses the catalog listing but scoped to a selected catalog section, handling empty/invalid sections gracefully.

- Category: [Web + Responsive Mobile]
- Key elements: Same global header as catalog landing (logo, nav, search, login/registration links, cart icon), Section navigation control with current section highlighted, Product list scoped to selected section using shared tile component, Paging or load-more control [TBD], Section-specific empty state message (e.g., 'No products in this section') with navigation back to other sections, Error state for invalid/nonexistent section with redirect option or safe default navigation, Availability indications and add-to-cart controls per F-07, Loading indicator when switching sections
- Associated flows: Switching catalog sections, Browsing products in a chosen section, Recovering from empty section states, Handling invalid or broken section links, Adding available items to cart from a section list

## Search Results [Web + Responsive Mobile]
Search-driven listing view showing products that match a text query, with integrated filters, empty states, and error handling for resilient discovery.

- Category: [Web + Responsive Mobile]
- Key elements: Global header with persistent search input prefilled with current query, Search results list using shared product tile component (name, image, price, availability), Result count or summary [TBD], Paging or load-more control [TBD], Inline validation feedback for invalid/empty queries, No-results empty state with guidance and actions (modify query, clear filters, go back to catalog), Error state for search backend failure with retry and option to return to default catalog, Filter access panel/controls for category and price (shared with catalog), Loading state while search is in progress
- Associated flows: Performing a product search, Viewing and scrolling search results, Handling no-results scenarios, Handling search service failures, Adjusting search query, Applying filters on search results, Adding items to cart from search results

## Catalog & Search with Filters Panel [Web + Responsive Mobile]
Shared filtered-browse experience overlaying catalog and search listings, focused on category and price refinement with strong state communication.

- Category: [Web + Responsive Mobile]
- Key elements: Filter trigger/control (e.g., sidebar on desktop, slide-over or dropdown on mobile) [TBD pattern], Category filter controls (e.g., checklist, tree, or chips) [TBD control type], Price range controls (min/max inputs and/or slider) [TBD pattern], Apply and Clear/Reset filters actions, Active filter summary (e.g., chips or textual summary) visible near the list, Inline validation for invalid price inputs (non-numeric, min>max, etc.), Empty state when filters yield no products with options to adjust or clear filters, Non-blocking message when category data cannot be loaded (filters hidden/disabled), Persistent product list area reflecting applied filters
- Associated flows: Filtering catalog by category, Filtering catalog by price range, Filtering search results by category and price, Viewing which filters are active, Clearing one or all filters, Recovering from over-filtering (no products match), Handling missing category configuration gracefully

## Product Detail [Web + Responsive Mobile]
Single-product page surfaced from listings and search that presents authoritative price/availability and key details, governing safe purchase eligibility.

- Category: [Web + Responsive Mobile]
- Key elements: Global header with navigation, search, login/registration, and cart icon, Product title and primary image/gallery [TBD specifics], Core details section including description (if available) and key attributes [TBD], Price display following F-07 rules, Availability status badge with consistent wording/styling, Primary call-to-action for add-to-cart when available and price/availability are confirmed, Disabled/hidden add-to-cart for unavailable or indeterminate items, with explanatory messaging, Error state for invalid or missing product ID with clear way back (e.g., to last list or default catalog), Graceful handling when non-critical attributes are missing (fields omitted but layout intact), Loading state while product details are fetched
- Associated flows: Opening product details from any list or search result, Reviewing product information, Adding available product to cart from detail, Being prevented from adding unavailable/indeterminate products, Recovering from invalid product links, Handling partial product data without breaking the view

## Cart View & Management [Web + Responsive Mobile]
Comprehensive cart screen for viewing, editing, and validating prospective purchases, ensuring consistent pricing and availability information before checkout.

- Category: [Web + Responsive Mobile]
- Key elements: Global header with navigation and cart state, Cart items list with shared row component showing product name, thumbnail, unit price, quantity control, line total, and availability status, Cart subtotal/total section with any taxes/shipping placeholders [TBD], Controls to change item quantities and remove items, with immediate total recalculation, Messages and indicators for items that became unavailable or changed price since addition, including required user actions (adjust/remove), Primary action to proceed to downstream checkout flow [out-of-scope destination], Empty cart state with guidance back to catalog/search, Error state when cart service retrieval fails with retry and option to start a new cart without breaking broader browsing, Loading state during cart retrieval and updates
- Associated flows: Reviewing items in cart, Changing quantities, Removing items from cart, Reacting to price changes on items already in cart, Reacting to items becoming unavailable in cart, Handling cart service failures, Proceeding from cart toward checkout (handoff to external flow)

## Add-to-Cart Feedback Overlay/Inline Confirmation [Web + Responsive Mobile]
Notification layer used across catalog, search, and detail screens to acknowledge add-to-cart attempts and surface any errors or unavailability conditions.

- Category: [Web + Responsive Mobile]
- Key elements: Visible success confirmation (toast, banner, or inline message) indicating item added and updated cart count, Inline error message if add-to-cart fails due to service error, Specific messaging if product becomes unavailable at add time, preventing addition, Optional quick link/button to view cart, Non-intrusive auto-dismiss behavior for transient notifications [TBD pattern]
- Associated flows: Adding items to cart from listings, Adding items to cart from product detail, Handling add-to-cart service failures, Handling last-moment unavailability at add time, Navigating to cart after successful add

## Guest-Friendly Login Screen [Web + Responsive Mobile]
Dedicated authentication screen surfaced when users choose to sign in, emphasizing optionality and preserving guest-first commerce flows.

- Category: [Web + Responsive Mobile]
- Key elements: Email/username input [TBD exact auth fields], Password input, Login/submit button, Link to registration screen, Forgot-password link or help entry [TBD availability], Inline validation and error messages for invalid credentials or missing fields, Non-blocking informational copy explaining benefits of logging in (e.g., saved preferences) without implying requirement, Post-login redirection logic to return to prior shopping context or catalog landing, with brief status message if preferences fail to load
- Associated flows: Logging in from catalog or header, Logging in from other contexts (e.g., before viewing cart preferences), Handling incorrect login attempts, Returning users to their previous shopping context after login, Applying preferences on login, with fallback if preference load fails

## Optional Registration Screen [Web + Responsive Mobile]
Account creation screen that supports discoverable yet optional registration aligned with guest-first principles.

- Category: [Web + Responsive Mobile]
- Key elements: Registration form fields [TBD: e.g., name, email, password, confirmation, consent], Create-account/Sign-up button, Validation messages for required fields and password rules [TBD specifics], Copy explaining benefits of registration in terms of saved preferences, not as a requirement, Link to existing login screen for users who already have an account, Privacy/terms acknowledgment [TBD], Post-registration confirmation with clear route back to catalog or prior context
- Associated flows: Creating a new account from catalog or header, Opting into saved preference capabilities, Handling registration validation errors, Returning to previous browsing or cart context after registration

## Authenticated Preferences Management [Web + Responsive Mobile]
Preferences screen or panel available to signed-in users, enabling them to configure how their catalog and search views default, with resilient error handling.

- Category: [Web + Responsive Mobile]
- Key elements: Preference options for catalog behavior (e.g., default sort order, default category filter, default price range) [TBD exact set], Controls for saving/updating preferences, Visual indicators of current saved preferences, Success confirmation message when preferences are saved, Error messaging when saving preferences fails, ensuring existing preferences are not overwritten, Informational copy on how preferences affect catalog and search, Link back to catalog or previous shopping context
- Associated flows: Viewing current shopping preferences, Updating default sort and/or filters, Saving new preferences, Handling preference save failures, Navigating back to a catalog shaped by updated preferences

## Catalog/Search with Applied Preferences Indicator [Web + Responsive Mobile]
Augmented state of catalog/search screens that exposes when and how authenticated preferences are in effect, including failure fallbacks.

- Category: [Web + Responsive Mobile]
- Key elements: Status banner or inline label showing active preference-driven settings (e.g., 'Sorted by [X]', 'Filtered by [Category]'), Control to clear or override preference-applied filters/sort [TBD specifics], Non-blocking banner or message when preference data fails to load (e.g., 'Using default view for now'), Consistent placement near list header or filters area, Behavior to hide or adjust indicator for guests or when no preferences are set
- Associated flows: Viewing catalog/search shaped by saved preferences, Understanding why the current view is sorted/filtered a certain way, Clearing or adjusting preference-driven defaults, Handling cases where preference loading fails but browsing continues

## Global Error & Service-Unavailable View [Web + Responsive Mobile]
Shared full-page error template invoked when core data cannot be loaded, standardizing messaging and recovery affordances.

- Category: [Web + Responsive Mobile]
- Key elements: Prominent error message describing the issue in non-technical language, Context-appropriate actions (retry, navigate back to home/catalog, or to other safe areas), Optional contact/support link [TBD], Branding-aligned illustration or icon [TBD], Accessibility-compliant focus management and announcements
- Associated flows: Handling catastrophic catalog service failures on initial load, Handling global outages that prevent cart retrieval or core flows, Giving users clear recovery or exit paths from unrecoverable errors

## Contextual Empty & Partial Data States Template [Web + Responsive Mobile]
Component-level template library for on-page empty and partial-error states reused across primary screens, ensuring consistent copy and actions.

- Category: [Web + Responsive Mobile]
- Key elements: Template variants for: no products, no results, no products match filters, section not found/empty, service unavailable, partial data, Short, human-readable messages for each variant, At least one recovery action per variant (retry, reset filters, navigate back, adjust query), Visual iconography or illustration slots [TBD], Guidelines for embedding templates within host screens without jarring layout shifts
- Associated flows: Encountering empty catalog sections, Seeing no search results, Seeing no products in a selected category or price range, Handling partial data from services while still rendering usable UIs

## Price & Availability Anomaly Resolution Overlay [Web + Responsive Mobile]
Specialized overlay or banner used across relevant screens when F-07 detects pricing or availability discrepancies, enforcing a single source of truth with explanation.

- Category: [Web + Responsive Mobile]
- Key elements: Modal or inline banner explaining that a price/availability mismatch was detected, Display of previous vs current price/availability where appropriate [TBD rules], Clear statement of the authoritative price/availability now in effect, Required acknowledgment or confirmation control when necessary before proceeding, Link or action to remove or adjust affected items (if cart-related)
- Associated flows: Resolving detected price mismatches across list, detail, and cart, Informing users of updated prices before checkout, Communicating when availability cannot be confirmed and purchase is blocked

## Header Authentication & Cart Access Strip [Web + Responsive Mobile]
Shared header component present across core screens, giving users consistent access to authentication, search, navigation, and the cart while honoring guest-first principles.

- Category: [Web + Responsive Mobile]
- Key elements: Logo/home link returning to catalog landing, Navigation links [TBD], Search input field accessible from all commerce views, Login and Register entry points with guest-friendly labeling, Cart icon with real-time item count, Responsive adjustments for mobile (e.g., collapsing nav without hamburger menu per constraints) [TBD design pattern]
- Associated flows: Returning to catalog from any screen, Initiating login from catalog, search, detail, or cart, Initiating registration from catalog, search, detail, or cart, Opening the cart from any view
