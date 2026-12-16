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
                OrderStatus.EN_ATTENTE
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
                OrderStatus.ANNULEE
        ));
        verify(tokenBalancePort).refund(festivalGoerId, totalCost);
    }
}
