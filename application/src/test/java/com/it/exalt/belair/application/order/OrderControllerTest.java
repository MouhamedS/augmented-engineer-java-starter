package com.it.exalt.belair.application.order;

import com.exalt.belair.buvette.BuvetteApplication;
import com.it.exalt.belair.domain.order.CancelOrderCommand;
import com.it.exalt.belair.domain.order.CancelOrderUseCase;
import com.it.exalt.belair.domain.order.InsufficientTokenBalanceException;
import com.it.exalt.belair.domain.order.ItemOutOfStockException;
import com.it.exalt.belair.domain.order.OrderCannotBeCancelledException;
import com.it.exalt.belair.domain.order.OrderNotFoundException;
import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderItemCommand;
import com.it.exalt.belair.domain.order.OrderLine;
import com.it.exalt.belair.domain.order.OrderReference;
import com.it.exalt.belair.domain.order.OrderStatus;
import com.it.exalt.belair.domain.order.PlaceOrderCommand;
import com.it.exalt.belair.domain.order.PlaceOrderUseCase;
import com.it.exalt.belair.domain.order.TokenCost;

import java.util.List;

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

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@WebMvcTest(OrderController.class)
@ContextConfiguration(classes = BuvetteApplication.class)
class OrderControllerTest {

    private static final String CREATE_ORDER_REQUEST = """
            {
              "festivalGoerId": "festival-goer-123",
              "items": [
                {"itemName": "Mojito", "quantity": 2},
                {"itemName": "Sandwich", "quantity": 1}
              ]
            }
            """;

    @Autowired
    private MockMvcTester mockMvcTester;

    @MockitoBean
    private PlaceOrderUseCase placeOrderUseCase;

    @MockitoBean
    private CancelOrderUseCase cancelOrderUseCase;

    @Test
    void givenUnacknowledgedOrder_whenDeletingOrder_thenReturnsNoContent() {
        MvcTestResult response = mockMvcTester.delete()
                .uri("/api/orders/ORDER-123")
                .exchange();

        assertThat(response).hasStatus(HttpStatus.NO_CONTENT);
        verify(cancelOrderUseCase).execute(
                new CancelOrderCommand(new OrderReference("ORDER-123"))
        );
    }

    @Test
    void givenAcknowledgedOrder_whenDeletingOrder_thenReturnsConflict() {
        doThrow(new OrderCannotBeCancelledException(new OrderReference("ORDER-123")))
                .when(cancelOrderUseCase)
                .execute(any());

        MvcTestResult response = mockMvcTester.delete()
                .uri("/api/orders/ORDER-123")
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
    }

    @Test
    void givenUnknownOrder_whenDeletingOrder_thenReturnsNotFound() {
        doThrow(new OrderNotFoundException(new OrderReference("ORDER-404")))
                .when(cancelOrderUseCase)
                .execute(any());

        MvcTestResult response = mockMvcTester.delete()
                .uri("/api/orders/ORDER-404")
                .exchange();

        assertThat(response).hasStatus(HttpStatus.NOT_FOUND);
    }

    @Test
    void givenAvailableItems_whenPostingOrder_thenReturnsOneOrderContainingAllItems() {
        Order order = new Order(
                new OrderReference("ORDER-123"),
                "festival-goer-123",
                List.of(
                        new OrderLine("Mojito", 2, new TokenCost(4, 0)),
                        new OrderLine("Sandwich", 1, new TokenCost(0, 3))
                ),
                new TokenCost(4, 3),
                OrderStatus.PENDING
        );
        when(placeOrderUseCase.execute(any(PlaceOrderCommand.class))).thenReturn(order);

        MvcTestResult response = mockMvcTester.post()
                .uri("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(CREATE_ORDER_REQUEST)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CREATED);
        assertThat(response).bodyJson().extractingPath("$.orderId").isEqualTo("ORDER-123");
        assertThat(response).bodyJson().extractingPath("$.status").isEqualTo("PENDING");
        assertThat(response).bodyJson().extractingPath("$.items[0].itemName").isEqualTo("Mojito");
        assertThat(response).bodyJson().extractingPath("$.items[0].quantity").isEqualTo(2);
        assertThat(response).bodyJson().extractingPath("$.items[1].itemName").isEqualTo("Sandwich");
        assertThat(response).bodyJson().extractingPath("$.totalCost.drinkTokens").isEqualTo(4);
        assertThat(response).bodyJson().extractingPath("$.totalCost.foodTokens").isEqualTo(3);

        ArgumentCaptor<PlaceOrderCommand> commandCaptor = ArgumentCaptor.forClass(PlaceOrderCommand.class);
        verify(placeOrderUseCase).execute(commandCaptor.capture());
        assertThat(commandCaptor.getValue()).isEqualTo(
                new PlaceOrderCommand(
                        "festival-goer-123",
                        List.of(
                                new OrderItemCommand("Mojito", 2),
                                new OrderItemCommand("Sandwich", 1)
                        )
                )
        );
    }

    @Test
    void givenUnavailableItem_whenPostingOrder_thenReturnsConflict() {
        doThrow(new ItemOutOfStockException("Mojito"))
                .when(placeOrderUseCase)
                .execute(any(PlaceOrderCommand.class));

        MvcTestResult response = mockMvcTester.post()
                .uri("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(CREATE_ORDER_REQUEST)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
    }

    @Test
    void givenLegacySingleItemRequest_whenPostingOrder_thenMapsItToOneOrderLine() {
        String legacyRequest = """
                {
                  "festivalGoerId": "festival-goer-123",
                  "itemName": "Mojito",
                  "quantity": 1
                }
                """;
        Order order = new Order(
                new OrderReference("ORDER-123"),
                "festival-goer-123",
                List.of(new OrderLine("Mojito", 1, new TokenCost(2, 0))),
                new TokenCost(2, 0),
                OrderStatus.PENDING
        );
        when(placeOrderUseCase.execute(any(PlaceOrderCommand.class))).thenReturn(order);

        MvcTestResult response = mockMvcTester.post()
                .uri("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(legacyRequest)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CREATED);
        ArgumentCaptor<PlaceOrderCommand> commandCaptor = ArgumentCaptor.forClass(PlaceOrderCommand.class);
        verify(placeOrderUseCase).execute(commandCaptor.capture());
        assertThat(commandCaptor.getValue().items())
                .containsExactly(new OrderItemCommand("Mojito", 1));
    }

    @Test
    void givenInsufficientTokens_whenPostingOrder_thenReturnsConflict() {
        doThrow(new InsufficientTokenBalanceException("festival-goer-123"))
                .when(placeOrderUseCase)
                .execute(any(PlaceOrderCommand.class));

        MvcTestResult response = mockMvcTester.post()
                .uri("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(CREATE_ORDER_REQUEST)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
    }
}
