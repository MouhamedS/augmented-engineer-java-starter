# Testing Guidelines

## Domain Module Testing Guidelines

Entry point: tests must drive the system through a use-case handler.

### High-level Principles

- Entry point: tests must drive the system through a use-case handler (the "primary" port implementation).
- Dependency Inversion: tests must depend only on abstractions (interfaces/ports), never on concrete technical implementations.
- Mocks and stubs are acceptable for isolating secondary ports.
- Do not create project-specific fake repositories or fake services by default.
- Add test infrastructure only when it provides a clear benefit and cannot be replaced by a mock or stub.
- Tests follow Given-When-Then (Behavior Driven) structure.
- The `var` keyword is prohibited in tests. Declare explicit local types.

### Mock ports example

```java
@ExtendWith(MockitoExtension.class)
class CreateOrderUseCaseTest {
    @Mock
    private OrderPort orderPort;

    @Mock
    private PaymentPort paymentPort;

    @InjectMocks
    private CreateOrderUseCase useCase;

    @Test
    void givenValidBasket_whenCreateOrder_thenOrderCreatedAndPaymentRequested() {
        CreateOrderCommand command = new CreateOrderCommand(/* valid command */);

        Order result = useCase.create(command);

        assertThat(result).isNotNull();
        verify(orderPort).save(any(Order.class));
        verify(paymentPort).requestPayment(any(PaymentRequest.class));
    }
}
```

### Test structure (Given-When-Then)

```java
@Test
void givenValidBasket_whenCreateOrder_thenOrderCreatedAndPaymentRequested() {
    // Given
    CreateOrderCommand command = new CreateOrderCommand(/* valid command */);

    // When
    Order result = fixture.useCase().create(command);

    // Then
    assertThat(result).isSuccessful();
}
```
