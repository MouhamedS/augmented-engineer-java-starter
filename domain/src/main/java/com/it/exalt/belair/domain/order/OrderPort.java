package com.it.exalt.belair.domain.order;

import java.util.Optional;

public interface OrderPort {

    Optional<Order> findByReference(OrderReference orderReference);

    void save(Order order);
}
