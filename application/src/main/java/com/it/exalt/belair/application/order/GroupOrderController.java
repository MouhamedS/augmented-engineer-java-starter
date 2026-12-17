package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.PlaceGroupOrderUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Exposes the endpoint for creating one order funded by multiple festival goers. */
@RestController
@RequestMapping("/api/group-orders")
public class GroupOrderController {

    private final PlaceGroupOrderUseCase placeGroupOrderUseCase;

    public GroupOrderController(PlaceGroupOrderUseCase placeGroupOrderUseCase) {
        this.placeGroupOrderUseCase = placeGroupOrderUseCase;
    }

    /** Creates the group order and returns the standard order response. */
    @PostMapping
    @Transactional
    public ResponseEntity<OrderResponse> createGroupOrder(@RequestBody CreateGroupOrderRequest request) {
        OrderResponse response = OrderResponse.from(
                placeGroupOrderUseCase.execute(request.toCommand())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
