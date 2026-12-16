package com.it.exalt.belair.infrastructure.order;

import com.it.exalt.belair.domain.order.CatalogItem;
import com.it.exalt.belair.domain.order.ItemCatalogPort;
import com.it.exalt.belair.infrastructure.order.persistence.CatalogItemJpaRepository;
import com.it.exalt.belair.infrastructure.order.persistence.OrderEntityMapper;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JpaItemCatalogAdapter implements ItemCatalogPort {

    private final CatalogItemJpaRepository catalogItemJpaRepository;
    private final OrderEntityMapper orderEntityMapper;

    public JpaItemCatalogAdapter(
            CatalogItemJpaRepository catalogItemJpaRepository,
            OrderEntityMapper orderEntityMapper
    ) {
        this.catalogItemJpaRepository = catalogItemJpaRepository;
        this.orderEntityMapper = orderEntityMapper;
    }

    @Override
    public Map<String, CatalogItem> findAllByNames(List<String> itemNames) {
        if (itemNames.isEmpty()) {
            return Map.of();
        }

        return catalogItemJpaRepository.findAllByItemNameIn(itemNames).stream()
                .map(orderEntityMapper::toDomain)
                .collect(Collectors.toUnmodifiableMap(CatalogItem::itemName, Function.identity()));
    }
}
