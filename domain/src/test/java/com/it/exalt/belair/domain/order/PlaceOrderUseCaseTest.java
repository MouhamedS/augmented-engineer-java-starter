package com.it.exalt.belair.domain.order;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlaceOrderUseCaseTest {

    @Mock
    private StockPort stockPort;

    @Mock
    private OrderPort orderPort;

    @Mock
    private ItemCatalogPort itemCatalogPort;

    @Mock
    private TokenBalancePort tokenBalancePort;

    @Mock
    private OrderReferenceGeneratorPort orderReferenceGeneratorPort;

    @InjectMocks
    private PlaceOrderUseCase placeOrderUseCase;

    @Test
    void givenAvailableItemsAndSufficientTokens_whenPlacingOrder_thenSavesOneOrderWithSeparateTokenCosts() {
        String festivalGoerId = "festival-goer-123";
        List<OrderItemCommand> items = List.of(
                new OrderItemCommand("Mojito", 2),
                new OrderItemCommand("Sandwich", 1)
        );
        PlaceOrderCommand command = new PlaceOrderCommand(festivalGoerId, items);
        when(stockPort.isAvailable("Mojito", 2)).thenReturn(true);
        when(stockPort.isAvailable("Sandwich", 1)).thenReturn(true);
        when(stockPort.deductIfAvailable("Mojito", 2)).thenReturn(true);
        when(stockPort.deductIfAvailable("Sandwich", 1)).thenReturn(true);
        when(itemCatalogPort.findAllByNames(List.of("Mojito", "Sandwich")))
                .thenReturn(Map.of(
                        "Mojito", new CatalogItem("Mojito", new TokenCost(2, 0)),
                        "Sandwich", new CatalogItem("Sandwich", new TokenCost(0, 3))
                ));
        when(tokenBalancePort.debitIfSufficient(festivalGoerId, new TokenCost(4, 3)))
                .thenReturn(true);
        OrderReference orderReference = new OrderReference("ORDER-123");
        when(orderReferenceGeneratorPort.generate()).thenReturn(orderReference);

        Order order = placeOrderUseCase.execute(command);

        assertThat(order.reference()).isEqualTo(orderReference);
        assertThat(order.festivalGoerId()).isEqualTo(festivalGoerId);
        assertThat(order.items()).containsExactly(
                new OrderLine("Mojito", 2, new TokenCost(4, 0)),
                new OrderLine("Sandwich", 1, new TokenCost(0, 3))
        );
        assertThat(order.totalCost()).isEqualTo(new TokenCost(4, 3));
        assertThat(order.status()).isEqualTo(OrderStatus.EN_ATTENTE);
        ArgumentCaptor<Order> savedOrder = ArgumentCaptor.forClass(Order.class);
        verify(stockPort).isAvailable("Mojito", 2);
        verify(stockPort).isAvailable("Sandwich", 1);
        verify(stockPort).deductIfAvailable("Mojito", 2);
        verify(stockPort).deductIfAvailable("Sandwich", 1);
        verify(itemCatalogPort).findAllByNames(List.of("Mojito", "Sandwich"));
        verify(orderReferenceGeneratorPort).generate();
        verify(tokenBalancePort).debitIfSufficient(festivalGoerId, new TokenCost(4, 3));
        verify(orderPort).save(savedOrder.capture());
        assertThat(savedOrder.getValue()).isEqualTo(order);
    }

    @Test
    void givenAnUnavailableItem_whenPlacingOrder_thenRejectsWithoutDebitingOrSaving() {
        String festivalGoerId = "festival-goer-123";
        PlaceOrderCommand command = new PlaceOrderCommand(festivalGoerId, List.of(
                new OrderItemCommand("Mojito", 1),
                new OrderItemCommand("Sandwich", 1)
        ));
        when(stockPort.isAvailable("Mojito", 1)).thenReturn(true);
        when(stockPort.isAvailable("Sandwich", 1)).thenReturn(false);

        assertThatThrownBy(() -> placeOrderUseCase.execute(command))
                .isInstanceOf(ItemOutOfStockException.class);

        verify(stockPort).isAvailable("Mojito", 1);
        verify(stockPort).isAvailable("Sandwich", 1);
        verify(stockPort, never()).deductIfAvailable(anyString(), anyInt());
        verify(itemCatalogPort, never()).findAllByNames(any());
        verify(orderReferenceGeneratorPort, never()).generate();
        verify(tokenBalancePort, never()).debitIfSufficient(any(), any());
        verify(orderPort, never()).save(any(Order.class));
    }

    @Test
    void givenInsufficientTokens_whenPlacingOrder_thenRejectsWithoutSavingOrder() {
        String festivalGoerId = "festival-goer-123";
        PlaceOrderCommand command = new PlaceOrderCommand(festivalGoerId, List.of(
                new OrderItemCommand("Mojito", 1)
        ));
        when(stockPort.isAvailable("Mojito", 1)).thenReturn(true);
        when(itemCatalogPort.findAllByNames(List.of("Mojito")))
                .thenReturn(Map.of("Mojito", new CatalogItem("Mojito", new TokenCost(2, 0))));
        when(tokenBalancePort.debitIfSufficient(festivalGoerId, new TokenCost(2, 0)))
                .thenReturn(false);
        when(orderReferenceGeneratorPort.generate()).thenReturn(new OrderReference("ORDER-123"));

        assertThatThrownBy(() -> placeOrderUseCase.execute(command))
                .isInstanceOf(InsufficientTokenBalanceException.class);

        verify(itemCatalogPort).findAllByNames(List.of("Mojito"));
        verify(orderReferenceGeneratorPort).generate();
        verify(tokenBalancePort).debitIfSufficient(festivalGoerId, new TokenCost(2, 0));
        verify(stockPort, never()).deductIfAvailable(anyString(), anyInt());
        verify(orderPort, never()).save(any(Order.class));
    }

    @Test
    void givenStockRunsOutDuringReservation_whenPlacingOrder_thenRejectsWithoutSavingOrder() {
        String festivalGoerId = "festival-goer-123";
        PlaceOrderCommand command = new PlaceOrderCommand(festivalGoerId, List.of(
                new OrderItemCommand("Mojito", 1)
        ));
        when(stockPort.isAvailable("Mojito", 1)).thenReturn(true);
        when(itemCatalogPort.findAllByNames(List.of("Mojito")))
                .thenReturn(Map.of("Mojito", new CatalogItem("Mojito", new TokenCost(2, 0))));
        when(orderReferenceGeneratorPort.generate()).thenReturn(new OrderReference("ORDER-123"));
        when(tokenBalancePort.debitIfSufficient(festivalGoerId, new TokenCost(2, 0)))
                .thenReturn(true);
        when(stockPort.deductIfAvailable("Mojito", 1)).thenReturn(false);

        assertThatThrownBy(() -> placeOrderUseCase.execute(command))
                .isInstanceOf(ItemOutOfStockException.class);

        verify(tokenBalancePort).debitIfSufficient(festivalGoerId, new TokenCost(2, 0));
        verify(stockPort).deductIfAvailable("Mojito", 1);
        verify(orderPort, never()).save(any(Order.class));
    }
}
