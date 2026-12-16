# Java Coding Guidelines

## 1. Introduction

This document outlines the Java coding conventions and best practices for the **Belair's Buvette** project.
These guidelines ensure a consistent, maintainable, and high-quality codebase across all modules
(Domain, Application, Infrastructure).

All code contributions MUST adhere to these guidelines.

## 2. General Principles

### 2.1 Clarity and Intent
- Write code that clearly expresses intention. Prefer explicit code over clever code.
- Use meaningful names for classes, methods, variables, and constants.
- A reader should understand the purpose of a piece of code without extensive comments.

### 2.2 Consistency
- Follow the conventions defined in this document across all modules.
- When in doubt, look at existing code patterns and replicate them.
- Enforce these rules through code reviews and automated tools (linters, formatters).

### 2.3 Modularity and Responsibility
- Each class should have a single, well-defined responsibility (SRP - Single Responsibility Principle).
- Avoid "god classes" or overly complex hierarchies.
- Keep methods focused and reasonably sized (aim for <20 lines when possible).

### 2.4 Testability
- Write code with testing in mind from the start.
- Minimize dependencies on third-party frameworks in core domain logic.
- Favor composition over inheritance; use dependency injection.

### 2.5 Local Type Declarations

- The `var` keyword is prohibited for local variable declarations.
- Declare every local variable with an explicit Java type.
- This rule applies to production code, tests, and documentation examples.

```java
// ✅ Good
OrderPort orderPort = new JpaOrderAdapter();
Optional<Order> order = orderPort.findById(orderId);

// ❌ Bad
var orderPort = new JpaOrderAdapter();
var order = orderPort.findById(orderId);
```

### 2.6 Hexagonal Architecture Alignment
- Respect module boundaries: Domain → Application, Domain → Infrastructure, but NOT Infrastructure ↔ Application.
- Ports (interfaces) define contracts; adapters implement them.
- Domain module remains framework-agnostic and technology-neutral.

---

## 3. Naming Conventions

### 3.1 Classes and Interfaces

#### Classes
- Use **PascalCase** (UpperCamelCase).
- Class names should be **nouns** that clearly describe what the class represents.
- Avoid generic names like `Manager`, `Handler`, or `Processor` unless they serve a specific architectural role.

**Examples:**
```java
// ✅ Good
class UserAccount { }
class OrderService { }
class JpaOrderAdapter { }
class InvalidOrderException { }

// ❌ Bad
public Optional<Order> findOrder(OrderId id) {
    return orderPort.findById(id).orElse(null);  // Returns null
}

```
#### Interfaces / Ports
- Use **PascalCase**.
- Prefer meaningful names over `I` prefix (Java convention).
- Name interfaces after **contracts** (what the implementer provides) or **abilities**.

**Examples:**
```java
// ✅ Good
interface UserPort { }
interface EmailSender { }
interface OrderPort { }

// ❌ Bad
interface IUserPort { }  // Redundant prefix
interface Doable { }  // Too vague
```

#### Abstract Classes
- Use **PascalCase** with `Abstract` prefix if the class is never meant to be instantiated directly.

**Examples:**
```java
// ✅ Good
abstract class BaseEntity { }
abstract class DomainEvent { }

// ❌ Bad
abstract class Entity { }  // Missing context
```

### 3.2 Methods and Functions

- Use **camelCase** (lowerCamelCase).
- Method names should be **verbs** describing the action they perform.
- Boolean-returning methods should start with `is`, `has`, `can`, or `should`.

**Examples:**
```java
// ✅ Good
void createOrder(OrderCommand cmd) { }
boolean isOrderValid() { }
List<User> findActiveUsers() { }
void sendNotification() { }

// ❌ Bad
void create_order(OrderCommand cmd) { }  // Wrong case
void processOrder() { }  // Vague
boolean orderIsValid() { }  // Poor boolean naming
void doSomething() { }  // Not descriptive
```

### 3.3 Constants

- Use **UPPER_SNAKE_CASE**.
- Place constants in a dedicated class or interface.
- Avoid magic numbers; use named constants instead.

**Examples:**
```java
// ✅ Good
public static final int MAX_RETRY_ATTEMPTS = 3;
public static final String DEFAULT_TIMEZONE = "UTC";
public static final Duration ORDER_TIMEOUT = Duration.ofMinutes(30);

// ❌ Bad
public static final int MAX_RETRIES = 3;  // Inconsistent
final int retryCount = 5;  // Should be constant
static final int x = 100;  // Non-descriptive
```

### 3.4 Variables and Fields

- Use **camelCase**.
- Be descriptive; single-letter variables are allowed only in loops (`i`, `j`, `x`, `y`).
- Use full words, not abbreviations (except well-known ones: `id`, `dto`, `uri`).

**Examples:**
```java
// ✅ Good
String userName;
List<Order> pendingOrders;
UUID customerId;
long createdAtTimestamp;

// ❌ Bad
String u;  // Too brief
List<Order> po;  // Abbreviation unclear
String usrNm;  // Unclear abbreviation
int x;  // Outside of loop context
```

### 3.5 Enums

- Use **PascalCase** for enum type names.
- Use **UPPER_SNAKE_CASE** for enum constants.

**Examples:**
```java
// ✅ Good
enum OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED
}

// ❌ Bad
enum order_status { }  // Wrong case
enum OrderStatus { pending, confirmed }  // Wrong constant case
```

### 3.6 Package Naming

- Use **lowercase**, **dot-separated** segments.
- Follow the Java convention: `com.company.project.module.domain`.
- For this project: `com.it.exalt.belair.{domain|application|infrastructure}.{feature}`.

**Examples:**
```
// ✅ Good
com.it.exalt.belair.domain.order
com.it.exalt.belair.application.controller.order
com.it.exalt.belair.infrastructure.persistence.order

// ❌ Bad
com.it.exalt.belair.OrderDomain  // PascalCase in package
com.it.exalt.Belair  // Capitalized
```

### 3.7 Acronyms and Abbreviations

- Treat an acronym as a word (PascalCase: `XmlParser`, not `XMLParser`).
- In constants, keep as `UPPER_SNAKE_CASE` (`XML_PARSER_TIMEOUT`).

**Examples:**
```java
// ✅ Good
class HttpClient { }
interface JsonSerializer { }
final String API_KEY = "...";

// ❌ Bad
class HTTPClient { }
interface JSONSerializer { }
final String APIKEY = "...";  // Not separated
```

---

## 4. Code Organization and Module Structure

### 4.1 Domain Module Organization

The Domain module is the core of the hexagonal architecture. It must remain **framework-agnostic**.

#### Directory Structure
```
domain/src/main/java/com/it/exalt/belair/domain/
├── shared/                          # Shared domain concepts
│   ├── event/
│   │   ├── DomainEvent.java        # Abstract/interface for all events
│   │   └── EventBus.java            # Port for event publishing
│   ├── vo/
│   │   ├── ValueObject.java         # Abstract base for value objects
│   │   └── AggregateId.java         # Base ID type
│   └── specification/
│       └── Specification.java       # Port for business rule checking
├── {feature}/                       # Feature-specific domain logic
│   ├── aggregate/
│   │   ├── {AggregateRoot}.java    # Root entity of aggregate
│   │   └── {Entity}.java            # Child entities
│   ├── vo/
│   │   └── {ValueObject}.java      # Value objects
│   ├── service/
│   │   └── {DomainService}.java    # Domain business logic
│   ├── event/
│   │   └── {DomainEvent}.java      # Feature-specific events
│   ├── port/
│   │   ├── {PrimaryPort}.java      # Use cases (inbound)
│   │   └── {SecondaryPort}.java    # Dependencies (outbound)
│   └── usecase/
│       ├── {UseCase}Command.java    # Commands for use cases
│       ├── {UseCase}Query.java      # Queries for use cases
│       └── {UseCaseHandler}.java    # Use case implementations
```

**Naming conventions for Domain:**
- Aggregate roots: Singular, descriptive nouns (`Order`, `Customer`, `Invoice`).
- Value objects: Descriptive nouns (`Money`, `EmailAddress`, `OrderStatus`).
- Services: `{Domain}Service` (e.g., `OrderValidationService`).
- Events: `{Action}{Entity}Event` or `{Entity}{ActionVerb}Event` (e.g., `OrderCreatedEvent`, `PaymentProcessedEvent`).
- Use cases: `{Action}{Entity}UseCase` (e.g., `CreateOrderUseCase`, `CancelInvoiceUseCase`).
- Commands: `{Action}{Entity}Command` (e.g., `CreateOrderCommand`).
- Queries: `{Entity}{Query}` (e.g., `FetchOrderQuery`).
- Ports (interfaces): `{Entity}Port` (e.g., `OrderPort`, `PaymentPort`).

#### Key Principles
- Every domain class should represent a **business concept**.
- No `@Entity`, `@Repository`, or framework annotations in the Domain module.
- Use `sealed` classes for better control over inheritance when appropriate (Java 17+).
- Prefer records for simple value objects (Java 14+).

**Example:**
```java
// ✅ Domain - No framework dependencies
public class Order {
    private final OrderId id;
    private final CustomerId customerId;
    private final List<OrderLine> lines;
    private OrderStatus status;

    public Order(OrderId id, CustomerId customerId, List<OrderLine> lines) {
        this.id = id;
        this.customerId = customerId;
        this.lines = List.copyOf(lines);
        this.status = OrderStatus.PENDING;
    }

    public void confirm() {
        if (this.status != OrderStatus.PENDING) {
            throw new InvalidOrderStateException();
        }
        this.status = OrderStatus.CONFIRMED;
    }
}
```

### 4.2 Application Module Organization

The Application module handles **HTTP/REST layer**, **DTOs**, and **coordination**.

#### Directory Structure
```
application/src/main/java/com/it/exalt/belair/application/
├── config/
│   └── ApplicationConfiguration.java # Spring configuration
├── controller/
│   └── {feature}/
│       ├── {Feature}Controller.java  # REST endpoints
│       └── {Feature}Dto.java         # Request/Response DTOs
├── mapper/
│   └── {Feature}Mapper.java          # DTO <-> Domain mapping
├── exception/
│   ├── ApiException.java             # Base exception
│   └── {Feature}ExceptionHandler.java # Feature-specific handlers
└── openapi/
    └── openapi.yaml                  # OpenAPI schema
```

**Naming conventions for Application:**
- Controllers: `{Feature}Controller` (e.g., `OrderController`).
- DTOs: `{Action}{Entity}Request`, `{Entity}Response` (e.g., `CreateOrderRequest`, `OrderResponse`).
- Mappers: `{Entity}Mapper` (e.g., `OrderMapper`).
- Exception handlers: `{Feature}ExceptionHandler` or `GlobalExceptionHandler`.

#### Key Principles
- All validation at the API boundary (input validation).
- DTOs should be simple and focused on API contracts (use records when suited).
- Use dependency injection to inject Domain services and ports.
- Controllers should be thin; delegate business logic to Domain services.
- Map Domain objects to DTOs only for responses.

**Example:**
```java
// ✅ Application - Thin controller
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final CreateOrderUseCase createOrderUseCase;
    private final OrderMapper mapper;

    public OrderController(CreateOrderUseCase useCase, OrderMapper mapper) {
        this.createOrderUseCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        Order order = createOrderUseCase.execute(mapper.toDomain(request));
        return ResponseEntity.ok(mapper.toResponse(order));
    }
}
```

### 4.3 Infrastructure Module Organization

The Infrastructure module implements **Ports** (external services, persistence, adapters).

#### Directory Structure
```
infrastructure/src/main/java/com/it/exalt/belair/infrastructure/
├── config/
│   └── InfrastructureConfiguration.java # Spring/persistence config
├── persistence/
│   └── {feature}/
│       ├── {Feature}JpaRepository.java  # Spring Data repository
│       ├── {Feature}Entity.java         # JPA entity
│       ├── {Feature}Mapper.java         # Entity <-> Domain mapping
│       └── Jpa{Feature}Adapter.java     # OrderPort implementation
├── external/
│   └── {service}/
│       ├── {Service}Client.java         # External API client
│       ├── {Service}Dto.java            # External DTO
│       └── {Service}Adapter.java        # Port implementation
├── messaging/
│   └── {Feature}EventPublisher.java     # Event bus implementation
└── migration/
    └── (Flyway/Liquibase scripts)       # Database migrations
```

**Naming conventions for Infrastructure:**
- JPA entities: `{Entity}Entity` (e.g., `OrderEntity`).
- Spring Data repositories: `{Entity}JpaRepository` (e.g., `OrderJpaRepository`).
- Adapters: `{Technology}{Entity}Adapter` (e.g., `JpaOrderAdapter`).
- External clients: `{Service}Client` (e.g., `PaymentServiceClient`).
- Event publishers: `{Feature}EventPublisher`.

#### Key Principles
- Infrastructure adapters implement Domain ports.
- Keep framework-specific annotations out of Domain layer.
- Use mapping layers to convert between JPA entities and Domain objects.
- Use PostgreSQL as the project's relational database, Spring Data JPA for relational persistence, and MapStruct to map between persistence entities and Domain objects.
- Configure database connection details through environment variables; do not hardcode credentials or machine-specific connection settings.
- External service clients should be isolated behind Port interfaces.
- Database schema changes tracked via Flyway/Liquibase.
- Run multi-step business operations that update persistent state in a single transaction when they must be atomic; failures must not leave partial updates.
- Keep technical persistence identifiers separate from domain or business references when they have different meaning or lifecycle.
- For Liquibase, keep ordered changesets in changelog files and use native Liquibase change types whenever available. Put SQL in dedicated files under the changelog `sql/` directory only for operations unsupported by the project's Liquibase version or edition, and reference them with `sqlFile`; do not embed raw SQL in changelog files.

**Example:**
```java
// ✅ Infrastructure - Adapter implementing a Domain port
@Repository
public class JpaOrderAdapter implements OrderPort {
    private final OrderJpaRepository jpaRepository;
    private final OrderMapper mapper;

    public JpaOrderAdapter(OrderJpaRepository jpaRepository, OrderMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public void save(Order order) {
        OrderEntity entity = mapper.toEntity(order);
        jpaRepository.save(entity);
    }

    @Override
    public Optional<Order> findById(OrderId id) {
        return jpaRepository.findById(id.value())
            .map(mapper::toDomain);
    }
}
```

### 4.4 Shared Conventions Across Modules

#### File Organization within a Package
- Keep one public class per file (exceptions: test utilities, inner classes).
- Related private utility classes can be in the same file if they're truly internal.
- For small enums or value objects used only locally, co-locate in the same file.

#### Order of Class Members
1. Static fields (constants, loggers).
2. Instance fields.
3. Constructors.
4. Public methods.
5. Protected/package-private methods.
6. Private methods.
7. Inner classes (if any).

**Example:**
```java
public class OrderService {
    // 1. Static fields
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);
    private static final int MAX_ITEMS = 100;

    // 2. Instance fields
    private final OrderPort orderPort;
    private final NotificationService notificationService;

    // 3. Constructors
    public OrderService(OrderPort orderPort, NotificationService notificationService) {
        this.orderPort = orderPort;
        this.notificationService = notificationService;
    }

    // 4. Public methods
    public Order createOrder(CreateOrderCommand cmd) { ... }

    // 5. Protected/package-private methods
    protected void validateOrder(Order order) { ... }

    // 6. Private methods
    private void sendNotification(Order order) { ... }
}

```

---

## 5. Coding Style and Best Practices

### 5.1 Formatting and Indentation

- **Indentation:** 4 spaces (never tabs).
- **Line length:** Max 120 characters. Break long lines logically.
- **Braces:** Always use braces, even for single-line statements (Java style: opening brace on same line).

**Examples:**
```java
// ✅ Good
if (order.isValid()) {
    processOrder(order);
}

// ✅ Good - Long method call
List<Order> activeOrders = orderPort.findByStatus(OrderStatus.ACTIVE)
    .stream()
    .filter(order -> order.getTotalAmount().isGreaterThan(100))
    .collect(Collectors.toList());

// ❌ Bad
if(order.isValid())
    processOrder(order);  // No braces

// ❌ Bad
List<Order> activeOrders = orderPort.findByStatus(OrderStatus.ACTIVE).stream().filter(order -> order.getTotalAmount().isGreaterThan(100)).collect(Collectors.toList());
```

### 5.2 Null Handling

- **Avoid null:** Use `Optional` instead of returning null.
- **Null checks:** Use `Objects.requireNonNull()` for constructor parameters.
- **Never suppress warnings:** If you must handle null, use explicit checks with meaningful error messages.

**Examples:**
```java
// ✅ Good - Optional
public Optional<Order> findOrder(OrderId id) {
    return orderPort.findById(id);
}

// ✅ Good - Null check in constructor
public OrderService(OrderPort orderPort) {
    this.orderPort = Objects.requireNonNull(orderPort, "orderPort cannot be null");
}

// ✅ Good - Optional chaining
order.getCustomer()
    .map(Customer::getEmail)
    .ifPresent(email -> sendNotification(email));

// ❌ Bad
public Optional<Order> findOrder(OrderId id) {
    return orderPort.findById(id).orElse(null);  // Returns null
}

// ❌ Bad
if (orderPort != null) {  // Should use requireNonNull
    // ...
}

```
### 5.3 Exception Handling

- **Create custom exceptions:** Extend `RuntimeException` for unchecked exceptions in the domain.
- **Don't swallow exceptions:** Always log or re-throw with context.
- **Use specific exception types:** Avoid catching generic `Exception`.
- **Provide meaningful messages:** Include context in exception messages.

**Examples:**
```java
// ✅ Good - Custom domain exception
public class InvalidOrderStateException extends RuntimeException {
    public InvalidOrderStateException(String message) {
        super(message);
    }
}

// ✅ Good - Specific exception handling
try {
    processPayment(order);
} catch (PaymentGatewayException e) {
    logger.error("Payment gateway failed for order: {}", order.getId(), e);
    throw new OrderProcessingException("Payment failed: " + e.getMessage(), e);
}

// ❌ Bad
try {
    processPayment(order);
} catch (Exception e) {  // Too generic
    e.printStackTrace();  // Never use printStackTrace
}

// ❌ Bad - Swallowed exception
try {
    processPayment(order);
} catch (PaymentGatewayException e) {
    // Silence
}
```

### 5.4 Collections

- **Use immutable collections:** `List.of()`, `Set.of()`, `Map.of()` when appropriate.
- **Defensive copying:** Return immutable copies to prevent external mutation.
- **Stream API:** Use for transformations; prefer explicit loops for side effects.

**Examples:**
```java
// ✅ Good - Immutable collection
private final List<OrderLine> lines;

public Order(List<OrderLine> lines) {
    this.lines = List.copyOf(lines);  // Defensive copy
}

public List<OrderLine> getLines() {
    return List.copyOf(lines);  // Return immutable copy
}

// ✅ Good - Stream for transformation
List<String> itemNames = order.getLines()
    .stream()
    .map(OrderLine::getItemName)
    .collect(Collectors.toList());

// ✅ Good - Explicit loop for side effects
for (OrderLine line : order.getLines()) {
    updateInventory(line.getItemId(), line.getQuantity());
}

// ❌ Bad
public List<OrderLine> getLines() {
    return lines;  // Direct reference, can be mutated
}

// ❌ Bad - Stream for side effects
order.getLines().stream()
    .forEach(line -> updateInventory(line.getItemId(), line.getQuantity()));
```

### 5.5 Strings and String Building

- **Use String templates** (Java 21+) or `String.format()` for complex strings.
- **Use `StringBuilder`** only in loops for repeated concatenation.
- **Avoid concatenation with `+`** in loops.

**Examples:**
```java
// ✅ Good - String template (Java 21+)
String message = "Order %d created for customer %s".formatted(order.getId(), customer.getName());

// ✅ Good - String.format()
String message = String.format("Order %d created for customer %s", order.getId(), customer.getName());

// ✅ Good - StringBuilder in loop
StringBuilder sql = new StringBuilder("SELECT * FROM orders WHERE ");
for (String criterion : criteria) {
    sql.append(criterion).append(" AND ");
}

// ❌ Bad
public Order findOrder(OrderId id) {
    return orderPort.findById(id).orElse(null);  // Returns null
}

// ❌ Bad
if (orderPort != null) {  // Should use requireNonNull
    // ...
}

```

### 5.6 Method Design

- **Keep methods focused:** One responsibility per method.
- **Limit parameters:** Prefer 0-3 parameters. Use objects/records for more.
- **Return consistent types:** Don't switch between null and empty collections.
- **Use early return:** Extract validation checks at the start.

**Examples:**
```java
// ✅ Good - Early return, single responsibility
public Optional<Order> findActiveOrder(OrderId id) {
    if (id == null) {
        return Optional.empty();
    }

    Order order = orderPort.findById(id).orElse(null);
    if (order == null || !order.isActive()) {
        return Optional.empty();
    }

    return Optional.of(order);
}

// ✅ Good - Command object for multiple parameters
public void createOrder(CreateOrderCommand command) {
    validateCommand(command);
    // ...
}

// ❌ Bad - Inconsistent return types
public List<Order> findOrders(String customerId) {
    if (customerId == null) {
        return null;  // null instead of empty list
    }
    return orderPort.findByCustomerId(customerId);
}

```

### 5.7 Comments and Documentation

- **Write self-documenting code:** Good names > comments.
- **Use JavaDoc for public APIs:** Classes, methods, and complex parameters.
- **Avoid obvious comments:** Don't comment what the code already says.
- **Explain "why":** Comments should explain intent, not mechanics.

**Examples:**
```java
// ✅ Good - Clear intent in code + JavaDoc for public API
/**
 * Creates a new order and triggers necessary domain events.
 *
 * @param command the command containing order details
 * @return the created order
 * @throws InvalidOrderException if command validation fails
 */
public Order createOrder(CreateOrderCommand command) {
    validateCommand(command);
    Order order = new Order(command.getCustomerId(), command.getLines());
    eventBus.publish(new OrderCreatedEvent(order));
    return order;
}

// ✅ Good - Explaining "why"
// We use TreeMap here because we need the orders sorted by creation date for reporting.
Map<LocalDateTime, Order> ordersByDate = new TreeMap<>(orderPort.findAll()
    .stream()
    .collect(Collectors.toMap(Order::getCreatedAt, Function.identity())));

// ❌ Bad - Obvious comment
// Increment i
i++;

// ❌ Bad - Misleading comment
// This is a magic validation method
public boolean validateOrder(Order order) { }
```

### 5.8 Using Final and Access Modifiers

- **Use `final` strategically:** Mark fields as `final` unless they're explicitly mutable.
- **Prefer `private`:** Only expose what's necessary.
- **Use `sealed`:** For controlled inheritance (Java 17+).
- **Use `record`:** For immutable data carriers (Java 14+).

**Examples:**
```java
// ✅ Good - Strategic use of final
public class Order {
    private final OrderId id;
    private final CustomerId customerId;
    private final List<OrderLine> lines;
    private OrderStatus status;  // Mutable, no final
}

// ✅ Good - Sealed class (Java 17+)
public sealed interface OrderEvent permits OrderCreatedEvent, OrderConfirmedEvent { }

// ✅ Good - Record for value object
public record Money(BigDecimal amount, String currency) {
    public Money {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
    }
}

// ❌ Bad - Missing final
public class Order {
    private OrderId id;
    private CustomerId customerId;
}

// ❌ Bad - Public field
public class Order {
    public String status;  // Should be private
}
```

### 5.9 Logging

- **Use SLF4J:** Consistent logging across the project.
- **Log at appropriate levels:**
  - `DEBUG`: Development/troubleshooting.
  - `INFO`: Important business events (order created, payment processed).
  - `WARN`: Degraded behavior (retry, fallback used).
  - `ERROR`: Failures (exceptions, validation failures).
- **Include context:** Use MDC (Mapped Diagnostic Context) for request tracing.
- **Avoid logging sensitive data:** No passwords, credit cards, or PII.

**Examples:**
```java
// ✅ Good - Appropriate log levels with context
private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

public Order createOrder(CreateOrderCommand command) {
    logger.debug("Processing order creation command: {}", command.getId());

    Order order = new Order(command.getCustomerId(), command.getLines());
    logger.info("Order created: id={}, customerId={}", order.getId(), order.getCustomerId());

    eventBus.publish(new OrderCreatedEvent(order));

    return order;
}

public void processPayment(Order order, PaymentDetails details) {
    try {
        paymentGateway.charge(order.getId(), details.getAmount());
        logger.info("Payment processed: orderId={}, amount={}", order.getId(), details.getAmount());
    } catch (PaymentGatewayException e) {
        logger.error("Payment failed for order: {}", order.getId(), e);
        throw new OrderProcessingException("Payment failed", e);
    }
}

// ❌ Bad - No context
logger.info("Processing order");

// ❌ Bad - Sensitive data
logger.info("Processing payment with card: {}", cardNumber);

// ❌ Bad - Using System.out
System.out.println("Order created: " + order.getId());
```

### 5.10 Testing in Production Code

- **Don't add test code to production:** Use dependency injection for testability.
- **Avoid `if (isTest())`:** Indicates tight coupling.
- **Use profiles:** Spring profiles or feature flags for environment-specific behavior.

**Examples:**
```java
// ✅ Good - Dependency injection enables testing
public class OrderService {
    private final OrderPort orderPort;
    private final NotificationService notificationService;

    public OrderService(OrderPort orderPort, NotificationService notificationService) {
        this.orderPort = orderPort;
        this.notificationService = notificationService;
    }
}

// ❌ Bad - Hard-coded dependencies make testing difficult
public class OrderService {
    public void createOrder(CreateOrderCommand command) {
        OrderPort orderPort = new JpaOrderAdapter();
        // ...
    }
}

```

---

## 6. Immutability and Value Objects

### 6.1 Immutability Principles

Immutability is a cornerstone of safe, predictable code. In the Domain module especially, favor immutability.

#### Rules
1. **All fields should be `final` by default.**
2. **No setters:** If mutation is needed, return a new instance (builder pattern).
3. **Use `List.copyOf()`, `Set.copyOf()`, `Map.copyOf()`** to prevent external mutation.
4. **Use Java records** for simple value objects (Java 14+).

**Examples:**
```java
// ✅ Good - Immutable entity
public class Order {
    private final OrderId id;
    private final CustomerId customerId;
    private final List<OrderLine> lines;
    private final OrderStatus status;
    private final LocalDateTime createdAt;

    public Order(OrderId id, CustomerId customerId, List<OrderLine> lines) {
        this.id = Objects.requireNonNull(id);
        this.customerId = Objects.requireNonNull(customerId);
        this.lines = List.copyOf(lines);
        this.status = OrderStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    // Return new instance instead of mutating
    public Order confirm() {
        if (this.status != OrderStatus.PENDING) {
            throw new InvalidOrderStateException();
        }
        return new Order(this.id, this.customerId, this.lines, OrderStatus.CONFIRMED, this.createdAt);
    }
}
```

### 6.2 Value Objects

Value objects are immutable, identity-less objects that represent a business concept.

#### Rules
1. **Value objects have no identity:** Two objects with the same values are interchangeable.
2. **Implement `equals()` and `hashCode()`** based on all fields (use records or `Objects.hash()`).
3. **Validate in constructor:** Enforce business rules.
4. **Small and focused:** One business concept per value object.

**Examples:**
```java
// ✅ Good - Value object using record
public record EmailAddress(String value) {
    public EmailAddress {
        Objects.requireNonNull(value, "email cannot be null");
        if (!value.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }
}

// ✅ Good - Value object with custom equals/hashCode
public class Money {
    private final BigDecimal amount;
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency) {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
        this.amount = amount;
        this.currency = currency;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return amount.compareTo(money.amount) == 0 && currency.equals(money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }
}

// ❌ Bad - Identity-based object masquerading as value object
public class Product {  // Treated as entity due to identity
    private Long id;
    private String name;

    // equals() based on id only
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id.equals(product.id);
    }
}
```

### 6.3 Building Immutable Objects

When you need more control than records provide, use the **builder pattern**.

**Example:**
```java
// ✅ Good - Builder for complex immutable object
public class Order {
    private final OrderId id;
    private final CustomerId customerId;
    private final List<OrderLine> lines;
    private final OrderStatus status;
    private final LocalDateTime createdAt;

    private Order(OrderBuilder builder) {
        this.id = Objects.requireNonNull(builder.id);
        this.customerId = Objects.requireNonNull(builder.customerId);
        this.lines = List.copyOf(builder.lines);
        this.status = builder.status != null ? builder.status : OrderStatus.PENDING;
        this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    }

    public static class OrderBuilder {
        private OrderId id;
        private CustomerId customerId;
        private List<OrderLine> lines = new ArrayList<>();
        private OrderStatus status;
        private LocalDateTime createdAt;

        public OrderBuilder id(OrderId id) {
            this.id = id;
            return this;
        }

        public OrderBuilder customerId(CustomerId customerId) {
            this.customerId = customerId;
            return this;
        }

        public OrderBuilder addLine(OrderLine line) {
            this.lines.add(line);
            return this;
        }

        public OrderBuilder status(OrderStatus status) {
            this.status = status;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}

// Usage:
Order order = new Order.OrderBuilder()
    .id(new OrderId(UUID.randomUUID()))
    .customerId(new CustomerId(123L))
    .addLine(new OrderLine(new ItemId(1L), 2))
    .build();
```

---

## 7. Domain-Driven Design Patterns

### 7.1 Domain Events

Domain events capture important business occurrences that aggregates publish.

#### Rules
1. **Immutable:** Events are records of what happened.
2. **Named in past tense:** `OrderCreatedEvent`, `PaymentProcessedEvent`.
3. **Contain all relevant context:** Enough info for handlers to act.
4. **Publish at critical moments:** When aggregate state changes significantly.

**Example:**
```java
// ✅ Good - Domain event
public record OrderCreatedEvent(
    OrderId orderId,
    CustomerId customerId,
    List<OrderLine> lines,
    LocalDateTime createdAt
) implements DomainEvent {
}

// ✅ Good - Publishing events
public class Order {
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    public void confirm() {
        if (this.status != OrderStatus.PENDING) {
            throw new InvalidOrderStateException();
        }
        this.status = OrderStatus.CONFIRMED;
        this.domainEvents.add(new OrderConfirmedEvent(this.id, LocalDateTime.now()));
    }

    public List<DomainEvent> getDomainEvents() {
        return List.copyOf(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }
}

// ❌ Bad - Event with mutable state
public class OrderCreatedEvent {
    public OrderId orderId;  // Public mutable field
    public LocalDateTime createdAt;  // Can be changed
}
```

### 7.2 Secondary Port Pattern

Secondary ports abstract persistence or external integrations from domain logic.

#### Rules
1. **Interface in Domain:** `OrderPort` (port).
2. **Implementation in Infrastructure:** `JpaOrderAdapter`.
3. **Work with aggregates:** The port returns and stores whole aggregates.
4. **Abstract underlying storage:** Domain code doesn't know it uses SQL, NoSQL, or an external service.

**Example:**
```java
// ✅ Good - Secondary port in Domain
public interface OrderPort {
    void save(Order order);
    Optional<Order> findById(OrderId id);
    List<Order> findByCustomerId(CustomerId customerId);
    void delete(OrderId id);
}

// ✅ Good - Adapter implementation in Infrastructure
@Repository
public class JpaOrderAdapter implements OrderPort {
    private final OrderJpaRepository jpaRepository;
    private final OrderMapper mapper;

    public JpaOrderAdapter(OrderJpaRepository jpaRepository, OrderMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public void save(Order order) {
        OrderEntity entity = mapper.toEntity(order);
        jpaRepository.save(entity);
    }

    @Override
    public Optional<Order> findById(OrderId id) {
        return jpaRepository.findById(id.value())
            .map(mapper::toDomain);
    }
}
```

### 7.3 Domain Services

Domain services contain business logic that doesn't naturally belong to a single aggregate.

#### Rules
1. **Stateless:** Domain services have no state.
2. **Use domain language:** Method names reflect business terms.
3. **Orchestrate aggregates:** Can call multiple repositories/aggregates.
4. **Return domain objects:** Not DTOs or database entities.

**Example:**
```java
// ✅ Good - Domain service
public class OrderFulfillmentService {
    private final OrderPort orderPort;
    private final InventoryPort inventoryPort;
    private final ShippingPort shippingPort;

    public OrderFulfillmentService(OrderPort orderPort,
                                   InventoryPort inventoryPort,
                                   ShippingPort shippingPort) {
        this.orderPort = orderPort;
        this.inventoryPort = inventoryPort;
        this.shippingPort = shippingPort;
    }

    public void fulfillOrder(OrderId orderId) {
        Order order = orderPort.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException(orderId));

        for (OrderLine line : order.getLines()) {
            inventoryPort.reserve(line.getItemId(), line.getQuantity());
        }

        Shipment shipment = shippingPort.scheduleShipment(order);
        order.markAsShipped(shipment.getTrackingNumber());
        orderPort.save(order);
    }
}

```

### 7.4 Factory Pattern for Complex Object Creation

Use factories to encapsulate complex creation logic.

**Example:**
```java
// ✅ Good - Factory for aggregate creation
public class OrderFactory {
    private final PricingService pricingService;

    public OrderFactory(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    public Order createOrderFromCommand(CreateOrderCommand command) {
        // Complex logic: validate, apply pricing, initialize state
        validateCustomer(command.getCustomerId());

        List<OrderLine> lines = command.getItems()
            .stream()
            .map(item -> createOrderLine(item))
            .collect(Collectors.toList());

        Order order = new Order(
            new OrderId(UUID.randomUUID()),
            command.getCustomerId(),
            lines
        );

        return order;
    }

    private OrderLine createOrderLine(ItemCommand itemCmd) {
        Money price = pricingService.getPrice(itemCmd.getItemId());
        return new OrderLine(itemCmd.getItemId(), itemCmd.getQuantity(), price);
    }
}
```

---

## 8. Java Version-Specific Features (Java 14+)

This project targets **Java 17+** for LTS stability. Leverage modern Java features for cleaner, more expressive code.

### 8.1 Records (Java 14+)

Records are ideal for immutable value objects and data carriers.

#### When to use
- Value objects with no behavior (or minimal behavior).
- DTOs and API contracts.
- Immutable data holders.

**Example:**
```java
// ✅ Good - Record for value object
public record Money(BigDecimal amount, String currency) {
    public Money {
        Objects.requireNonNull(amount, "amount cannot be null");
        Objects.requireNonNull(currency, "currency cannot be null");
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount must be non-negative");
        }
    }

    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Cannot add different currencies");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }
}

// ✅ Good - Record for command/query
public record CreateOrderCommand(CustomerId customerId, List<OrderLineCommand> items) {
    public CreateOrderCommand {
        Objects.requireNonNull(customerId);
        items = List.copyOf(items);
    }
}

// ✅ Good - Record for DTO
public record OrderResponse(
    String id,
    String customerId,
    List<OrderLineResponse> lines,
    String status,
    LocalDateTime createdAt
) {
}

// ❌ Bad - Using class for simple value object
public class Money {
    private final BigDecimal amount;
    private final String currency;

    public Money(BigDecimal amount, String currency) { }

    @Override
    public boolean equals(Object o) { }

    @Override
    public int hashCode() { }

    @Override
    public String toString() { }
}
```

### 8.2 Sealed Classes (Java 17+)

Sealed classes restrict which classes can extend them, enabling exhaustive pattern matching.

#### When to use
- Domain event hierarchies (restrict to known event types).
- Restricted inheritance with known implementations.
- Improve type safety and pattern matching.

**Example:**
```java
// ✅ Good - Sealed event hierarchy
public sealed interface DomainEvent permits OrderCreatedEvent, OrderConfirmedEvent, OrderShippedEvent {
    LocalDateTime occurredAt();
}

public record OrderCreatedEvent(OrderId orderId, LocalDateTime occurredAt) implements DomainEvent { }
public record OrderConfirmedEvent(OrderId orderId, LocalDateTime occurredAt) implements DomainEvent { }
public record OrderShippedEvent(OrderId orderId, String trackingNumber, LocalDateTime occurredAt) implements DomainEvent { }

// ✅ Good - Pattern matching on sealed type
public String describeEvent(DomainEvent event) {
    return switch (event) {
        case OrderCreatedEvent e -> "Order created: " + e.orderId();
        case OrderConfirmedEvent e -> "Order confirmed: " + e.orderId();
        case OrderShippedEvent e -> "Order shipped: " + e.trackingNumber();
    };
}

// ❌ Bad - Unrestricted inheritance
public abstract class DomainEvent {
    // Can be extended by any class
}
```

### 8.3 Text Blocks (Java 13+)

Text blocks simplify multi-line strings (JSON, SQL, etc.).

**Example:**
```java
// ✅ Good - Text block for JSON
String jsonTemplate = """
    {
        "orderId": "%s",
        "customerId": "%s",
        "total": %.2f
    }
    """;

// ✅ Good - Text block for SQL
String querySql = """
    SELECT o.id, o.customer_id, o.status
    FROM orders o
    WHERE o.created_at > ?
      AND o.status = ?
    ORDER BY o.created_at DESC
    """;

// ❌ Bad - Concatenated string
String jsonTemplate = "{
" +
    "  \"orderId\": \"" + orderId + "\",
" +
    "  \"customerId\": \"" + customerId + "\",
" +
    "  \"total\": " + total + "
" +
"}";
```

### 8.4 Pattern Matching for `instanceof` (Java 16+)

Simplifies type checking and casting.

**Example:**
```java
// ✅ Good - Pattern matching
public void handleEvent(Object event) {
    if (event instanceof OrderCreatedEvent orderEvent) {
        logger.info("Order created: {}", orderEvent.orderId());
        notifyCustomer(orderEvent.customerId());
    } else if (event instanceof OrderConfirmedEvent confirmEvent) {
        logger.info("Order confirmed: {}", confirmEvent.orderId());
        scheduleShipment(confirmEvent.orderId());
    }
}

// ❌ Bad - Traditional instanceof
public void handleEvent(Object event) {
    if (event instanceof OrderCreatedEvent) {
        OrderCreatedEvent orderEvent = (OrderCreatedEvent) event;
        logger.info("Order created: {}", orderEvent.orderId());
    }
}
```

### 8.5 Switch Expressions (Java 14+)

Switch expressions return values and support pattern matching.

**Example:**
```java
// ✅ Good - Switch expression
public String getStatusDescription(OrderStatus status) {
    return switch (status) {
        case PENDING -> "Awaiting confirmation";
        case CONFIRMED -> "Processing payment";
        case SHIPPED -> "On the way";
        case DELIVERED -> "Order complete";
        case CANCELLED -> "Cancelled by customer";
    };
}

// ✅ Good - Switch with multiple cases
public BigDecimal getShippingCost(OrderStatus status, DeliveryType deliveryType) {
    return switch (deliveryType) {
        case STANDARD -> BigDecimal.valueOf(5.0);
        case EXPEDITED -> BigDecimal.valueOf(15.0);
        case OVERNIGHT -> BigDecimal.valueOf(30.0);
    };
}

// ❌ Bad - Traditional switch with fall-through
public String getStatusDescription(OrderStatus status) {
    switch (status) {
        case PENDING:
            return "Awaiting confirmation";
        case CONFIRMED:
            return "Processing payment";
        default:
            throw new IllegalArgumentException("Unknown status: " + status);
    }
}
```

---

## 9. Summary and Enforcement

### 9.1 Key Takeaways

1. **Clarity over cleverness:** Write code that's easy to understand.
2. **Consistency:** Follow conventions across all modules.
3. **Domain-driven:** Keep Domain module framework-agnostic and focused on business logic.
4. **Immutability:** Prefer final fields and immutable objects.
5. **Modern Java:** Use records, sealed classes, and pattern matching.
6. **Testing in mind:** Design for testability from the start.
7. **Documentation:** Use meaningful names and JavaDoc for public APIs.

### 9.2 Enforcement

These guidelines are enforced through:

- **Code reviews:** Mandatory review by at least one peer before merge.
- **Static analysis:** SonarQube, Checkstyle, and PMD configurations.
- **IDE inspections:** IntelliJ IDEA inspections aligned with this guideline.
- **Automated formatting:** Spotless or Palantir Java Code Formatter for consistent style.
- **Testing:** Unit tests (Domain), integration tests (Application/Infrastructure).

### 9.3 When in Doubt

1. Look at existing code in the module.
2. Consult the AGENTS.md file for architectural guidance.
3. Ask in code review; don't guess.
4. Prefer explicit over implicit; clarity over brevity.

### 9.4 Continuous Improvement

This document is **living documentation.** As the team evolves its practices:

- Update guidelines based on lessons learned.
- Raise issues if guidelines seem outdated.
- Propose amendments through pull requests with clear rationale.
- Keep the codebase and guidelines in sync.

---

## Appendix: Useful Resources

- [Java Language Features (Java 14-17+)](https://docs.oracle.com/en/java/javase/17/docs/api/)
- [Domain-Driven Design by Eric Evans](https://domainlanguage.com/ddd/)
- [Hexagonal Architecture (Ports & Adapters)](https://alistair.cockburn.us/hexagonal-architecture/)
- [Clean Code by Robert C. Martin](https://www.oreilly.com/library/view/clean-code-a/9780136083238/)
- [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)
