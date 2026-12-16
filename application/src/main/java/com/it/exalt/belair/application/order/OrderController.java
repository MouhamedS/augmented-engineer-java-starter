package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.CancelOrderCommand;
import com.it.exalt.belair.domain.order.CancelOrderUseCase;
import com.it.exalt.belair.domain.order.OrderReference;
import com.it.exalt.belair.domain.order.PlaceOrderUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.transaction.annotation.Transactional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final PlaceOrderUseCase placeOrderUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;

    public OrderController(
            PlaceOrderUseCase placeOrderUseCase,
            CancelOrderUseCase cancelOrderUseCase
    ) {
        this.placeOrderUseCase = placeOrderUseCase;
        this.cancelOrderUseCase = cancelOrderUseCase;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        OrderResponse response = OrderResponse.from(
                placeOrderUseCase.execute(request.toCommand())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{orderReference}")
    @Transactional
    public ResponseEntity<Void> cancelOrder(@PathVariable String orderReference) {
        cancelOrderUseCase.execute(
                new CancelOrderCommand(new OrderReference(orderReference))
        );
        return ResponseEntity.noContent().build();
    }
}
