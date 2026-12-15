package com.it.exalt.belair.application.order;

import com.exalt.belair.buvette.BuvetteApplication;
import com.it.exalt.belair.domain.order.ItemOutOfStockException;
import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderStatus;
import com.it.exalt.belair.domain.order.PlaceOrderCommand;
import com.it.exalt.belair.domain.order.PlaceOrderUseCase;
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
              "itemName": "Mojito",
              "quantity": 1
            }
            """;

    @Autowired
    private MockMvcTester mockMvcTester;

    @MockitoBean
    private PlaceOrderUseCase placeOrderUseCase;

    @Test
    void givenAvailableItem_whenPostingOrder_thenReturnsCreatedOrderAndIdentifier() {
        Order order = new Order(
                "order-123",
                "festival-goer-123",
                "Mojito",
                1,
                OrderStatus.EN_ATTENTE
        );
        when(placeOrderUseCase.execute(any(PlaceOrderCommand.class))).thenReturn(order);

        MvcTestResult response = mockMvcTester.post()
                .uri("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(CREATE_ORDER_REQUEST)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CREATED);
        assertThat(response).bodyJson().extractingPath("$.orderId").isEqualTo("order-123");
        assertThat(response).bodyJson().extractingPath("$.status").isEqualTo("EN_ATTENTE");

        ArgumentCaptor<PlaceOrderCommand> commandCaptor = ArgumentCaptor.forClass(PlaceOrderCommand.class);
        verify(placeOrderUseCase).execute(commandCaptor.capture());
        assertThat(commandCaptor.getValue()).isEqualTo(
                new PlaceOrderCommand("festival-goer-123", "Mojito", 1)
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
}
