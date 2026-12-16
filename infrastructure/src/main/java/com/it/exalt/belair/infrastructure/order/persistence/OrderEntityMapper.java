package com.it.exalt.belair.infrastructure.order.persistence;

import com.it.exalt.belair.domain.order.CatalogItem;
import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderLine;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderEntityMapper {

    @Mapping(target = "unitCost.drinkTokens", source = "drinkTokenCost")
    @Mapping(target = "unitCost.foodTokens", source = "foodTokenCost")
    CatalogItem toDomain(CatalogItemEntity entity);

    @Mapping(target = "orderReference", source = "reference.value")
    @Mapping(target = "drinkTokenCost", source = "totalCost.drinkTokens")
    @Mapping(target = "foodTokenCost", source = "totalCost.foodTokens")
    OrderEntity toEntity(Order order);

    @Mapping(target = "drinkTokenCost", source = "totalCost.drinkTokens")
    @Mapping(target = "foodTokenCost", source = "totalCost.foodTokens")
    OrderItemEntity toEntity(OrderLine orderLine);
}
