package com.it.exalt.belair.infrastructure.order;

import com.it.exalt.belair.domain.order.OrderReference;
import com.it.exalt.belair.domain.order.OrderReferenceGeneratorPort;
import com.it.exalt.belair.infrastructure.order.persistence.OrderReferenceJpaRepository;

public class JpaOrderReferenceGeneratorAdapter implements OrderReferenceGeneratorPort {

    private final OrderReferenceJpaRepository orderReferenceJpaRepository;

    public JpaOrderReferenceGeneratorAdapter(OrderReferenceJpaRepository orderReferenceJpaRepository) {
        this.orderReferenceJpaRepository = orderReferenceJpaRepository;
    }

    @Override
    public OrderReference generate() {
        String reference = orderReferenceJpaRepository.nextOrderReference();
        if (reference == null) {
            throw new IllegalStateException("Database did not generate an order reference");
        }
        return new OrderReference(reference);
    }
}
