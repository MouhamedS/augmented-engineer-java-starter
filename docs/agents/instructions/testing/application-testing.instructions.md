## API Testing Guidelines (Application Module)

- Contract-driven: assert response shape and status against the documented API contract.
- Unit tests use Mockito with `@ExtendWith(MockitoExtension.class)`, `@Mock`, `@InjectMocks` and AssertJ.
- Integration tests share an `@ApplicationIntegrationTest` meta-annotation.
- Integration tests use MockMvcTester instead of mixing MockMvc and RestAssured.
- AssertJ and AssertJ-DB are used for fluent assertions.
- Integration tests use `@Sql` for scenario data and the shared cleanup SQL before and after each test.
- SQL declarations use `@SqlMergeMode(SqlMergeMode.MergeMode.MERGE)`.
- Do not create project-specific fake implementations unless a simple mock or stub is insufficient.
- Avoid multiple Spring contexts without a real technical justification.
- Use RestAssured or lightweight HTTP clients only when MockMvcTester is not suitable.
- The `var` keyword is prohibited in tests. Declare explicit local types.
