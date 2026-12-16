## Infrastructure Testing Guidelines

- Use Testcontainers for all driven adapters that require a real database or external service. Verify persisted state on success and rollback/no partial updates on failure when the operation is transactional.
- Validate Liquibase changelogs, including referenced SQL files, against a clean database started by Testcontainers.
- Keep migration SQL outside changelog files and use native Liquibase change types for supported operations; see [Java Coding Guidelines](../coding/java-coding-guidelines.md#key-principles).
- Unit tests use AssertJ and Mockito annotations when isolation is required.
- Integration tests use AssertJ-DB for database creation and update assertions.
- Integration tests share an `@InfrastructureIntegrationTest` meta-annotation when a common infrastructure context is needed.
- Integration tests use the shared cleanup SQL before and after each test.
- Integration tests use `@Sql` for scenario-specific initial data.
- SQL declarations use `@SqlMergeMode(SqlMergeMode.MergeMode.MERGE)`.
- Do not use `MockitoExtension` in Spring or Testcontainers integration tests.
- Do not create project-specific fake implementations unless a simple mock or stub is insufficient.
- The `var` keyword is prohibited in tests. Declare explicit local types.

```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Testcontainers
@SqlMergeMode(SqlMergeMode.MergeMode.MERGE)
@Sql(
    scripts = "/sql/cleanup.sql",
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Sql(
    scripts = "/sql/cleanup.sql",
    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD
)
public @interface InfrastructureIntegrationTest {
}
```

```java
@InfrastructureIntegrationTest
class JpaOrderAdapterIT {
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
        .withDatabaseName("buvette_test")
        .withUsername("test")
        .withPassword("test");

    @Test
    void savesAndLoadsUser() {
        // Test the real infrastructure adapter.
    }
}
```
