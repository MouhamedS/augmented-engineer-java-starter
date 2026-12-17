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
class PlaceGroupOrderUseCaseTest {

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
    private PlaceGroupOrderUseCase placeGroupOrderUseCase;

    @Test
    void givenSufficientContributions_whenPlacingGroupOrder_thenSavesOneOrderAndDebitsOnlyRequiredTokens() {
        PlaceGroupOrderCommand command = new PlaceGroupOrderCommand(
                List.of(new OrderItemCommand("Mojito", 1)),
                List.of(
                        new GroupOrderContributionCommand("festival-goer-123", new TokenCost(1, 0)),
                        new GroupOrderContributionCommand("festival-goer-456", new TokenCost(2, 0))
                )
        );
        when(stockPort.isAvailable("Mojito", 1)).thenReturn(true);
        when(itemCatalogPort.findAllByNames(List.of("Mojito")))
                .thenReturn(Map.of("Mojito", new CatalogItem("Mojito", new TokenCost(2, 0))));
        when(orderReferenceGeneratorPort.generate()).thenReturn(new OrderReference("ORDER-GROUP-123"));
        when(tokenBalancePort.debitIfSufficient("festival-goer-123", new TokenCost(1, 0)))
                .thenReturn(true);
        when(tokenBalancePort.debitIfSufficient("festival-goer-456", new TokenCost(1, 0)))
                .thenReturn(true);
        when(stockPort.deductIfAvailable("Mojito", 1)).thenReturn(true);

        Order order = placeGroupOrderUseCase.execute(command);

        assertThat(order.reference()).isEqualTo(new OrderReference("ORDER-GROUP-123"));
        assertThat(order.festivalGoerId()).isEqualTo("festival-goer-123");
        assertThat(order.items()).containsExactly(
                new OrderLine("Mojito", 1, new TokenCost(2, 0))
        );
        assertThat(order.totalCost()).isEqualTo(new TokenCost(2, 0));
        assertThat(order.contributions()).containsExactly(
                new OrderContribution("festival-goer-123", new TokenCost(1, 0)),
                new OrderContribution("festival-goer-456", new TokenCost(1, 0))
        );
        verify(tokenBalancePort).debitIfSufficient("festival-goer-123", new TokenCost(1, 0));
        verify(tokenBalancePort).debitIfSufficient("festival-goer-456", new TokenCost(1, 0));
        ArgumentCaptor<Order> savedOrder = ArgumentCaptor.forClass(Order.class);
        verify(orderPort).save(savedOrder.capture());
        assertThat(savedOrder.getValue()).isEqualTo(order);
    }

    @Test
    void givenInsufficientPooledContributions_whenPlacingGroupOrder_thenRejectsBeforeDebitingOrSaving() {
        PlaceGroupOrderCommand command = new PlaceGroupOrderCommand(
                List.of(new OrderItemCommand("Mojito", 1)),
                List.of(new GroupOrderContributionCommand(
                        "festival-goer-123",
                        new TokenCost(1, 0)
                ))
        );
        when(stockPort.isAvailable("Mojito", 1)).thenReturn(true);
        when(itemCatalogPort.findAllByNames(List.of("Mojito")))
                .thenReturn(Map.of("Mojito", new CatalogItem("Mojito", new TokenCost(2, 0))));

        assertThatThrownBy(() -> placeGroupOrderUseCase.execute(command))
                .isInstanceOf(InsufficientGroupContributionsException.class);

        verify(tokenBalancePort, never()).debitIfSufficient(anyString(), any());
        verify(stockPort, never()).deductIfAvailable(anyString(), anyInt());
        verify(orderReferenceGeneratorPort, never()).generate();
        verify(orderPort, never()).save(any(Order.class));
    }
}
