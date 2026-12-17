package com.it.exalt.belair.application.order;

import com.exalt.belair.buvette.BuvetteApplication;
import com.it.exalt.belair.domain.order.CancelOrderUseCase;
import com.it.exalt.belair.domain.order.GroupOrderContributionCommand;
import com.it.exalt.belair.domain.order.InsufficientGroupContributionsException;
import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderContribution;
import com.it.exalt.belair.domain.order.OrderItemCommand;
import com.it.exalt.belair.domain.order.OrderLine;
import com.it.exalt.belair.domain.order.OrderReference;
import com.it.exalt.belair.domain.order.OrderStatus;
import com.it.exalt.belair.domain.order.PlaceGroupOrderCommand;
import com.it.exalt.belair.domain.order.PlaceGroupOrderUseCase;
import com.it.exalt.belair.domain.order.PlaceOrderUseCase;
import com.it.exalt.belair.domain.order.TokenCost;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@WebMvcTest({OrderController.class, GroupOrderController.class})
@ContextConfiguration(classes = BuvetteApplication.class)
class GroupOrderControllerTest {

    private static final String GROUP_ORDER_REQUEST = """
            {
              "items": [
                {"itemName": "Mojito", "quantity": 1}
              ],
              "contributions": [
                {"festivalGoerId": "festival-goer-123", "drinkTokens": 1, "foodTokens": 0},
                {"festivalGoerId": "festival-goer-456", "drinkTokens": 1, "foodTokens": 0}
              ]
            }
            """;

    @Autowired
    private MockMvcTester mockMvcTester;

    @MockitoBean
    private PlaceOrderUseCase placeOrderUseCase;

    @MockitoBean
    private CancelOrderUseCase cancelOrderUseCase;

    @MockitoBean
    private PlaceGroupOrderUseCase placeGroupOrderUseCase;

    @Test
    void givenSufficientContributions_whenSubmittingGroupOrder_thenReturnsOneCreatedOrder() {
        Order groupOrder = new Order(
                new OrderReference("ORDER-GROUP-123"),
                "festival-goer-123",
                List.of(new OrderLine("Mojito", 1, new TokenCost(2, 0))),
                new TokenCost(2, 0),
                OrderStatus.PENDING,
                List.of(
                        new OrderContribution("festival-goer-123", new TokenCost(1, 0)),
                        new OrderContribution("festival-goer-456", new TokenCost(1, 0))
                )
        );
        when(placeGroupOrderUseCase.execute(any(PlaceGroupOrderCommand.class))).thenReturn(groupOrder);

        MvcTestResult response = mockMvcTester.post()
                .uri("/api/group-orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(GROUP_ORDER_REQUEST)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CREATED);
        assertThat(response).bodyJson().extractingPath("$.orderId").isNotNull();
        assertThat(response).bodyJson().extractingPath("$.items[0].itemName").isEqualTo("Mojito");
        ArgumentCaptor<PlaceGroupOrderCommand> commandCaptor =
                ArgumentCaptor.forClass(PlaceGroupOrderCommand.class);
        verify(placeGroupOrderUseCase).execute(commandCaptor.capture());
        assertThat(commandCaptor.getValue()).isEqualTo(new PlaceGroupOrderCommand(
                List.of(new OrderItemCommand("Mojito", 1)),
                List.of(
                        new GroupOrderContributionCommand("festival-goer-123", new TokenCost(1, 0)),
                        new GroupOrderContributionCommand("festival-goer-456", new TokenCost(1, 0))
                )
        ));
    }

    @Test
    void givenInsufficientPooledTokens_whenSubmittingGroupOrder_thenReturnsConflict() {
        doThrow(new InsufficientGroupContributionsException())
                .when(placeGroupOrderUseCase)
                .execute(any(PlaceGroupOrderCommand.class));

        MvcTestResult response = mockMvcTester.post()
                .uri("/api/group-orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(GROUP_ORDER_REQUEST)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
    }
}
