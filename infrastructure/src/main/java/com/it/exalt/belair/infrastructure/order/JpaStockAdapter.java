package com.it.exalt.belair.infrastructure.order;

import com.it.exalt.belair.domain.order.StockPort;
import com.it.exalt.belair.infrastructure.order.persistence.CatalogItemJpaRepository;

public class JpaStockAdapter implements StockPort {

    private final CatalogItemJpaRepository catalogItemJpaRepository;

    public JpaStockAdapter(CatalogItemJpaRepository catalogItemJpaRepository) {
        this.catalogItemJpaRepository = catalogItemJpaRepository;
    }

    @Override
    public boolean isAvailable(String itemName, int quantity) {
        return catalogItemJpaRepository.existsByItemNameAndStockQuantityGreaterThanEqual(itemName, quantity);
    }

    @Override
    public boolean deductIfAvailable(String itemName, int quantity) {
        return catalogItemJpaRepository.deductIfAvailable(itemName, quantity) == 1;
    }
}
