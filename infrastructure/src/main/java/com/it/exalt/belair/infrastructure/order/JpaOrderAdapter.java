package com.it.exalt.belair.infrastructure.order;

import java.util.Optional;

import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderPort;
import com.it.exalt.belair.domain.order.OrderReference;
import com.it.exalt.belair.infrastructure.order.persistence.OrderEntity;
import com.it.exalt.belair.infrastructure.order.persistence.OrderEntityMapper;
import com.it.exalt.belair.infrastructure.order.persistence.OrderJpaRepository;
import org.springframework.transaction.annotation.Transactional;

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
        Optional<OrderEntity> existingOrder =
                orderJpaRepository.findByOrderReference(order.reference().value());
        if (existingOrder.isPresent()) {
            OrderEntity orderEntity = existingOrder.get();
            orderEntity.updateStatus(order.status().name());
            orderJpaRepository.save(orderEntity);
            return;
        }

        orderJpaRepository.save(orderEntityMapper.toEntity(order));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> findByReference(OrderReference orderReference) {
        return orderJpaRepository.findByOrderReference(orderReference.value())
                .map(orderEntityMapper::toDomain);
    }
}
