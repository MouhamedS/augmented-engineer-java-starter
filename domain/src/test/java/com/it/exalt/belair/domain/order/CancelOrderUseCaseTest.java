package com.it.exalt.belair.domain.order;

import java.util.List;
import java.util.Optional;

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
class CancelOrderUseCaseTest {

    @Mock
    private OrderPort orderPort;

    @Mock
    private TokenBalancePort tokenBalancePort;

    @InjectMocks
    private CancelOrderUseCase cancelOrderUseCase;

    @Test
    void givenUnacknowledgedOrder_whenCancelling_thenCancelsOrderAndRefundsTokens() {
        String festivalGoerId = "festival-goer-123";
        OrderReference orderReference = new OrderReference("ORDER-123");
        TokenCost totalCost = new TokenCost(2, 0);
        Order order = new Order(
                orderReference,
                festivalGoerId,
                List.of(new OrderLine("Mojito", 1, totalCost)),
                totalCost,
                OrderStatus.PENDING
        );
        when(orderPort.findByReference(orderReference)).thenReturn(Optional.of(order));
        CancelOrderCommand command = new CancelOrderCommand(orderReference);

        cancelOrderUseCase.execute(command);

        ArgumentCaptor<Order> cancelledOrder = ArgumentCaptor.forClass(Order.class);
        verify(orderPort).findByReference(orderReference);
        verify(orderPort).save(cancelledOrder.capture());
        assertThat(cancelledOrder.getValue()).isEqualTo(new Order(
                orderReference,
                festivalGoerId,
                order.items(),
                totalCost,
                OrderStatus.CANCELLED
        ));
        verify(tokenBalancePort).refund(festivalGoerId, totalCost);
    }

    @Test
    void givenUnacknowledgedGroupOrder_whenCancelling_thenRefundsEachContribution() {
        OrderReference orderReference = new OrderReference("ORDER-GROUP-123");
        List<OrderContribution> contributions = List.of(
                new OrderContribution("festival-goer-123", new TokenCost(1, 0)),
                new OrderContribution("festival-goer-456", new TokenCost(1, 0))
        );
        Order order = new Order(
                orderReference,
                "festival-goer-123",
                List.of(new OrderLine("Mojito", 1, new TokenCost(2, 0))),
                new TokenCost(2, 0),
                OrderStatus.PENDING,
                contributions
        );
        when(orderPort.findByReference(orderReference)).thenReturn(Optional.of(order));

        cancelOrderUseCase.execute(new CancelOrderCommand(orderReference));

        ArgumentCaptor<Order> cancelledOrder = ArgumentCaptor.forClass(Order.class);
        verify(orderPort).save(cancelledOrder.capture());
        assertThat(cancelledOrder.getValue().status()).isEqualTo(OrderStatus.CANCELLED);
        assertThat(cancelledOrder.getValue().contributions()).isEqualTo(contributions);
        verify(tokenBalancePort).refund("festival-goer-123", new TokenCost(1, 0));
        verify(tokenBalancePort).refund("festival-goer-456", new TokenCost(1, 0));
    }

    @Test
    void givenAcknowledgedOrder_whenCancelling_thenRejectsWithoutSavingOrRefunding() {
        OrderReference orderReference = new OrderReference("ORDER-123");
        Order order = new Order(
                orderReference,
                "festival-goer-123",
                List.of(new OrderLine("Mojito", 1, new TokenCost(2, 0))),
                new TokenCost(2, 0),
                OrderStatus.ACKNOWLEDGED
        );
        when(orderPort.findByReference(orderReference)).thenReturn(Optional.of(order));

        assertThatThrownBy(() -> cancelOrderUseCase.execute(new CancelOrderCommand(orderReference)))
                .isInstanceOf(OrderCannotBeCancelledException.class);

        verify(orderPort).findByReference(orderReference);
        verify(orderPort, never()).save(any(Order.class));
        verify(tokenBalancePort, never()).refund(any(), any());
    }

    @Test
    void givenUnknownOrder_whenCancelling_thenReportsOrderNotFound() {
        OrderReference orderReference = new OrderReference("ORDER-404");
        when(orderPort.findByReference(orderReference)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> cancelOrderUseCase.execute(new CancelOrderCommand(orderReference)))
                .isInstanceOf(OrderNotFoundException.class);

        verify(orderPort).findByReference(orderReference);
        verify(orderPort, never()).save(any(Order.class));
        verify(tokenBalancePort, never()).refund(any(), any());
    }
}
