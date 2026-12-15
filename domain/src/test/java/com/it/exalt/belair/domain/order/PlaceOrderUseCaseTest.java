package com.it.exalt.belair.domain.order;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlaceOrderUseCaseTest {

    @Mock
    private StockPort stockPort;

    @Mock
    private OrderPort orderPort;

    @InjectMocks
    private PlaceOrderUseCase placeOrderUseCase;

    @Test
    void givenIdentifiedFestivalGoerAndAvailableItem_whenPlacingOrder_thenCreatesPendingOrderWithIdentifier() {
        String festivalGoerId = "festival-goer-123";
        String itemName = "Mojito";
        int quantity = 1;
        PlaceOrderCommand command = new PlaceOrderCommand(festivalGoerId, itemName, quantity);
        when(stockPort.isAvailable(itemName, quantity)).thenReturn(true);

        Order order = placeOrderUseCase.execute(command);

        assertThat(order.id()).isNotBlank();
        assertThat(order.festivalGoerId()).isEqualTo(festivalGoerId);
        assertThat(order.itemName()).isEqualTo(itemName);
        assertThat(order.quantity()).isEqualTo(quantity);
        assertThat(order.status()).isEqualTo(OrderStatus.EN_ATTENTE);
        ArgumentCaptor<Order> savedOrder = ArgumentCaptor.forClass(Order.class);
        verify(stockPort).isAvailable(itemName, quantity);
        verify(orderPort).save(savedOrder.capture());
        assertThat(savedOrder.getValue()).isEqualTo(order);
    }

    @Test
    void givenIdentifiedFestivalGoerAndUnavailableItem_whenPlacingOrder_thenRejectsOrder() {
        String festivalGoerId = "festival-goer-123";
        String itemName = "Mojito";
        int quantity = 1;
        PlaceOrderCommand command = new PlaceOrderCommand(festivalGoerId, itemName, quantity);
        when(stockPort.isAvailable(itemName, quantity)).thenReturn(false);

        assertThatThrownBy(() -> placeOrderUseCase.execute(command))
                .isInstanceOf(ItemOutOfStockException.class);

        verify(stockPort).isAvailable(itemName, quantity);
        verify(orderPort, never()).save(any(Order.class));
    }
}
