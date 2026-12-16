package com.it.exalt.belair.infrastructure.order.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CatalogItemJpaRepository extends JpaRepository<CatalogItemEntity, String> {

    List<CatalogItemEntity> findAllByItemNameIn(List<String> itemNames);

    boolean existsByItemNameAndStockQuantityGreaterThanEqual(String itemName, int quantity);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
            UPDATE CatalogItemEntity item
            SET item.stockQuantity = item.stockQuantity - :quantity
            WHERE item.itemName = :itemName
              AND item.stockQuantity >= :quantity
            """)
    int deductIfAvailable(
            @Param("itemName") String itemName,
            @Param("quantity") int quantity
    );
}
