package com.it.exalt.belair.infrastructure.order;

import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderPort;
import com.it.exalt.belair.infrastructure.order.persistence.OrderEntityMapper;
import com.it.exalt.belair.infrastructure.order.persistence.OrderJpaRepository;

public class JpaOrderAdapter implements OrderPort {

    private final OrderJpaRepository orderJpaRepository;
    private final OrderEntityMapper orderEntityMapper;

    public JpaOrderAdapter(
            OrderJpaRepository orderJpaRepository,
            OrderEntityMapper orderEntityMapper
    ) {
        this.orderJpaRepository = orderJpaRepository;
        this.orderEntityMapper = orderEntityMapper;
    }

    @Override
    public void save(Order order) {
        orderJpaRepository.save(orderEntityMapper.toEntity(order));
    }
}
