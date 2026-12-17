# Project Status

This page describes the current implementation state of the Bel'Air's Buvette backend.
It complements [FEATURES.md](../FEATURES.md), which defines the target user stories, and the
[feature specifications](./features/), which describe the expected behavior per module.

> [!NOTE]
> The status below reflects the code on `main` at the time of writing. Update this page when a
> feature moves from planned to implemented.

## Implemented Capabilities

### Individual and Multi-Item Orders

- `POST /api/orders` accepts either a multi-item `items` list or the legacy `itemName` and
  `quantity` pair.
- Item costs are resolved from the `catalog_items` table through `ItemCatalogPort`.
- The order is rejected as a whole when an item is out of stock or when the festival goer's drink
  or food token balance is insufficient.
- An accepted order is persisted as one `orders` row with its `order_items` rows in a single
  transaction.

### Group Orders

- `POST /api/group-orders` accepts the requested items and one or more festival goer contributions.
- Contributions are allocated in request order, separately for drink tokens and food tokens.
- Only the amount required to cover the order cost is debited from each contributor.
- The allocated contributions are persisted in `order_contributions`, so cancellation can refund
  each contributor.
- The order is rejected when the pooled offers do not cover the order cost, when a contributor
  cannot cover the allocated share, or when an item is out of stock.

### Order Cancellation

- `DELETE /api/orders/{orderReference}` cancels an order whose status is `PENDING`.
- The order status becomes `CANCELLED` and the debited tokens are refunded: the order total for an
  individual order, or each recorded contribution for a group order.
- `ACKNOWLEDGED` and already `CANCELLED` orders are rejected with `409 Conflict`.
- An unknown order reference returns `404 Not Found`.

## API Surface

| Method | Path | Success | Error responses |
|--------|------|---------|-----------------|
| `POST` | `/api/orders` | `201 Created` | `409 Conflict` |
| `POST` | `/api/group-orders` | `201 Created` | `409 Conflict` |
| `DELETE` | `/api/orders/{orderReference}` | `204 No Content` | `404 Not Found`, `409 Conflict` |

See the [Order API](./api/order-api.md) reference for request and response payloads and error
details.

## Domain Model

| Type | Responsibility |
|------|----------------|
| `Order` | Order aggregate: reference, owner, lines, total cost, status, and contributions |
| `OrderLine` | Requested item with quantity and computed token cost |
| `TokenCost` | Drink and food token amounts, with addition and multiplication operations |
| `OrderContribution` | Actual token amount allocated from one festival goer to a group order |
| `OrderStatus` | `PENDING`, `ACKNOWLEDGED`, `CANCELLED` |
| `PlaceOrderUseCase` | Validates stock, prices items, debits the owner, and saves an individual order |
| `PlaceGroupOrderUseCase` | Allocates pooled contributions, debits contributors, and saves a group order |
| `CancelOrderUseCase` | Cancels a `PENDING` order and refunds the owner or each contributor |

The Domain module defines the secondary ports implemented by the Infrastructure module:

- `OrderPort` — load an order by reference and save an order;
- `TokenBalancePort` — debit tokens when sufficient and refund tokens;
- `StockPort` — check availability and deduct stock;
- `ItemCatalogPort` — resolve item costs;
- `OrderReferenceGeneratorPort` — generate unique order references.

## Persistence

Order persistence uses PostgreSQL, Spring Data JPA, MapStruct, and Liquibase. Hibernate validates
the schema against the JPA mappings (`spring.jpa.hibernate.ddl-auto=validate`), and Liquibase
applies the changesets listed in `db.changelog-master.yaml`.

| Table | Content |
|-------|---------|
| `catalog_items` | Item names, drink and food token costs, and stock quantity |
| `festival_goer_token_balances` | Drink and food token balances per festival goer |
| `orders` | Order reference, festival goer, status, and total token costs |
| `order_items` | Requested items, quantities, and costs for each order |
| `order_contributions` | Allocated contribution per festival goer for group orders |

Database check constraints prevent negative token balances, costs, and quantities. Saving an
existing order reference updates only its status.

## Testing

| Module | Tests |
|--------|-------|
| Domain | `PlaceOrderUseCaseTest`, `PlaceGroupOrderUseCaseTest`, `CancelOrderUseCaseTest` |
| Application | `OrderControllerTest`, `GroupOrderControllerTest`, `OrderPlacementIT`, `GroupOrderPlacementIT` |
| Infrastructure | Persistence behavior is exercised by the Application integration tests against PostgreSQL |

Application integration tests extend `PostgreSqlApplicationTest` and run against a Testcontainers
PostgreSQL 16 database with `@Sql` scenario fixtures and shared cleanup.

Run the tests with the Gradle wrapper:

```bash
./gradlew :domain:test
./gradlew :application:test
./gradlew build
```

On Windows:

```powershell
.\gradlew.bat :domain:test
.\gradlew.bat :application:test
.\gradlew.bat build
```

## Not Yet Implemented

The following user stories from [FEATURES.md](../FEATURES.md) have specifications but no use case or
API endpoint in the current backend:

- consult the remaining token balance;
- change an order and review a requested change;
- acknowledge an order and mark it as ready;
- transfer tokens between festival goers;
- water reminders.

`OrderStatus.ACKNOWLEDGED` is already defined, but no use case transitions an order to that status.
The API also has no authentication or authorization layer and no generated OpenAPI specification
yet.

## Recent Changes

| Date | Change |
|------|--------|
| 2026-12-17 | Group orders: pooled contributions, allocation and persistence of contributions, refund of each contributor on cancellation |
| 2026-12-16 | Order cancellation: domain use case, `DELETE /api/orders/{orderReference}`, `404` and `409` error mapping |
| 2026-12-16 | JPA order persistence aligned with the domain model and Liquibase schema |
| 2026-12-16 | Multi-item orders: `items` list on order creation with per-item costs |
| 2026-12-15 | Order creation endpoint and persisted order references |
