# User flows

## Guest Browses, Refines, and Builds Cart
Guest lands on catalog, navigates sections, uses search and filters, views product details, and builds a cart with robust error/empty handling.

### Diagram

```mermaid
graph TD
  classDef screen fill:#f2f2f2,stroke:#111,color:#111,font-size:12px;
  classDef state fill:#ffe6e6,stroke:#c00,color:#111,font-size:12px;

  A[Landing]:::screen
  D[Catalog]:::screen
  E[Catalog Section]:::screen
  F[Search Results]:::screen
  G[Filters]:::screen
  H[Product Detail]:::screen
  I[Cart]:::screen
  K[Error / Empty State]:::state

  A --> D
  D --> E
  E --> D
  D --> F
  F --> G
  G --> F
  F --> H
  H --> I
  I --> D

  D --> K
  F --> K
  G --> K
  H --> K
  I --> K
  K --> D
```

## Authenticated Shopping with Preferences
Authenticated user logs in, has preferences applied to catalog and search, shops across views, and experiences non-blocking fallbacks on failure.

### Diagram

```mermaid
graph TD
  classDef screen fill:#f2f2f2,stroke:#111,color:#111,font-size:12px;
  classDef state fill:#ffe6e6,stroke:#c00,color:#111,font-size:12px;

  C[Login]:::screen
  D[Catalog]:::screen
  J[Preferences]:::screen
  F[Search Results]:::screen
  G[Filters]:::screen
  H[Product Detail]:::screen
  I[Cart]:::screen
  K[Error / Empty State]:::state

  C --> D
  D --> J
  J --> D
  D --> F
  F --> G
  G --> F
  F --> H
  H --> I
  I --> D

  D --> K
  F --> K
  G --> K
  H --> K
  I --> K
  J --> K
  K --> D
```

## Task-Focused Seeker Uses Search and Filters
User quickly finds a specific product via search and filters from the catalog and adds it to the cart, with clear feedback on empty and error states.

### Diagram

```mermaid
graph TD
  classDef screen fill:#f2f2f2,stroke:#111,color:#111,font-size:12px;
  classDef state fill:#ffe6e6,stroke:#c00,color:#111,font-size:12px;

  A[Landing]:::screen
  D[Catalog]:::screen
  F[Search Results]:::screen
  G[Filters]:::screen
  H[Product Detail]:::screen
  I[Cart]:::screen
  K[Error / Empty State]:::state

  A --> D
  D --> F
  F --> G
  G --> F
  F --> H
  H --> I
  I --> D

  D --> K
  F --> K
  G --> K
  H --> K
  I --> K
  K --> D
```

## Deliberate Cart Builder Manages Cart
User browses catalog and sections, adds items from lists and details into the cart, adjusts quantities, and handles availability or price changes via clear states.

### Diagram

```mermaid
graph TD
  classDef screen fill:#f2f2f2,stroke:#111,color:#111,font-size:12px;
  classDef state fill:#ffe6e6,stroke:#c00,color:#111,font-size:12px;

  A[Landing]:::screen
  D[Catalog]:::screen
  E[Catalog Section]:::screen
  F[Search Results]:::screen
  G[Filters]:::screen
  H[Product Detail]:::screen
  I[Cart]:::screen
  K[Error / Empty State]:::state

  A --> D
  D --> E
  E --> D
  D --> F
  F --> H
  H --> I
  I --> D

  D --> G
  F --> G
  G --> D
  G --> F

  D --> K
  E --> K
  F --> K
  G --> K
  H --> K
  I --> K
  K --> D
```
