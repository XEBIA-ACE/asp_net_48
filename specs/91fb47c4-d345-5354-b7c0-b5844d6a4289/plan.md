# Implementation Plan: 91fb47c4-d345-5354-b7c0-b5844d6a4289

## Technical Context
- Codebase grounding snapshot (5fcfb5a9bff70d63)
- unresolved reference (component:Controllers/ProductsController.cs)
- unresolved reference (component:ProductsController)
- Accepted impact analysis (sha256:cce2d6bfe502381729a32015bc1dca6c7435e1fa38d0964bd091d550e715b171)
- Implement only against Accepted impact analysis (revision 1) (fingerprint sha256:cce2d6bfe502381729a32015bc1dca6c7435e1fa38d0964bd091d550e715b171)
- Resolve or explicitly accept the following implementation-readiness items:
  - How will the CI pipeline be updated to discover and run the new .NET Framework xUnit tests?
  - Lack of test project artifacts or symbols.
  - No HTTP routing/attribute metadata for ProductsController.
  - No build/CI configuration or test-runner integration data.
  - No transaction traces or database/ORM interactions linked to ProductsController.
  - No-match classification (all acceptance criteria unmapped): Initial classification (net-new capability) has a noted caveat: Characterization test suites and xUnit tests are common in .NET projects, and the requirement’s domain objects (products, customers, orders) might exist under different names than the specific controllers/services/repositories searched, so it’s plausible related tests already exist under alternate naming.
  - No-match consistency check raised a caveat about this classification: Characterization test suites and xUnit tests are common in .NET projects, and the requirement’s domain objects (products, customers, orders) might exist under different names than the specific controllers/services/repositories searched, so it’s plausible related tests already exist under alternate naming.
  - Only ProductsController structural facts and high-level dependency modules were available; no runtime traces, HTTP routing metadata, or test projects were detected.
  - Requirement detail is incomplete (see evidence_gaps); no conflicting existing implementation was found
  - What exact routes and HTTP verbs are exposed by ProductsController that must be captured by characterization tests?
  - Which specific xUnit test project name and namespace layout will be used to target ProductsController?

## Contract Changes
- change required
- No database tables or ORM models were detected in relation to ProductsController; data access appears unobserved in the provided insights. — change required

## Security and Quality
- Any new characterization tests around ProductsController should avoid introducing security-sensitive test data, but no authentication/authorization surfaces were detected in the structural facts.
- Preserve the availability, reliability, and observability constraints grounded by 5fcfb5a9bff70d63

## Verification Plan
- **S1-AC1**: Given the existing .NET Framework solution with Controllers, Services, Repositories, Data, and Models folders, when a developer restores NuGet packages and builds the solution including the new test project, then the test project compiles successfully and all tests execute against the current runtime without errors.
- **S1-AC2**: Given the existing health check endpoint behavior (GET api/health returns "Service is running."), when the characterization tests for the Health controller run against the current application, then they assert that the health endpoint returns HTTP 200 and the exact response body string currently produced, and these tests pass.
- **S1-AC3**: Given the current Products and Customers workflows (list, get by id, create, update, delete) implemented via controllers over the in-memory data, when the characterization tests are run, then they cover at least: GET all returning the current seed list, GET by valid id returning an item, GET by missing id returning 404, and POST/PUT/DELETE scenarios asserting the present HTTP status codes and response payload structure, with all such tests passing against the existing implementation.
- **S1-AC4**: Given the current Orders workflow (list, get by id, create, delete) and its validation rules implemented via services and controllers over the in-memory store, when the characterization tests for orders run, then they cover: successful create with valid product, customer, and positive quantity, and failing create cases for invalid product, invalid customer, and non-positive quantity, asserting the current HTTP status codes (including 400 for invalid cases) and any response payload shape, with all such tests passing.
- **S1-AC5**: Given the service layer types in the Services directory, when the characterization tests are executed, then they include tests that directly invoke the order-related service logic to assert present validation behaviors (e.g., invalid customer or product, non-positive quantity) and outcome types, and these tests pass without requiring changes to the service implementations.
- **S1-AC6**: Given the repository types in the Repositories directory and the static InMemoryDataStore in the Data directory, when repository-level characterization tests run, then they assert the current initial counts and lookup behaviors for products, customers, and orders (including not-found cases) based on the seeded data, and all such tests pass.
- **S1-AC7**: Given the new xUnit test project has been added, when the solution is executed through the existing or a basic CI test command (e.g., using the appropriate test runner for the current .NET Framework/xUnit setup), then the tests run non-interactively and produce a pass/fail outcome suitable for later comparison after migration.
- **IMPACT**: Characterization tests need to cover ProductsController behaviors across list/get/create/update/delete workflows, but no current tests were detected in the structural data.