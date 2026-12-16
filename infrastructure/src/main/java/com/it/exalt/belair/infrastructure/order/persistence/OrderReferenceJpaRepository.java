package com.it.exalt.belair.infrastructure.order.persistence;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

public interface OrderReferenceJpaRepository extends Repository<OrderEntity, Long> {

    @Query(
            value = "SELECT 'ORDER-' || LPAD(nextval('order_reference_sequence')::TEXT, 8, '0')",
            nativeQuery = true
    )
    String nextOrderReference();
}
