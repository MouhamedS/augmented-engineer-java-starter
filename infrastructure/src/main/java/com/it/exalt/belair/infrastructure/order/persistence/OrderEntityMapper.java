package com.it.exalt.belair.infrastructure.order.persistence;

import com.it.exalt.belair.domain.order.CatalogItem;
import com.it.exalt.belair.domain.order.Order;
import com.it.exalt.belair.domain.order.OrderContribution;
import com.it.exalt.belair.domain.order.OrderLine;
import com.it.exalt.belair.domain.order.OrderReference;
import com.it.exalt.belair.domain.order.OrderStatus;
import com.it.exalt.belair.domain.order.TokenCost;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderEntityMapper {

    default Order toDomain(OrderEntity entity) {
        return new Order(
                new OrderReference(entity.getOrderReference()),
                entity.getFestivalGoerId(),
                entity.getItems().stream().map(this::toDomain).toList(),
                new TokenCost(entity.getDrinkTokenCost(), entity.getFoodTokenCost()),
                OrderStatus.valueOf(entity.getStatus()),
                entity.getContributions().stream().map(this::toDomain).toList()
        );
    }

    default OrderLine toDomain(OrderItemEntity entity) {
        return new OrderLine(
                entity.getItemName(),
                entity.getQuantity(),
                new TokenCost(entity.getDrinkTokenCost(), entity.getFoodTokenCost())
        );
    }

    @Mapping(target = "unitCost.drinkTokens", source = "drinkTokenCost")
    @Mapping(target = "unitCost.foodTokens", source = "foodTokenCost")
    CatalogItem toDomain(CatalogItemEntity entity);

    default OrderEntity toEntity(Order order) {
        return new OrderEntity(
                order.reference().value(),
                order.festivalGoerId(),
                order.status().name(),
                order.totalCost().drinkTokens(),
                order.totalCost().foodTokens(),
                order.items().stream().map(this::toEntity).toList(),
                order.contributions().stream().map(this::toEntity).toList()
        );
    }

    default OrderContribution toDomain(OrderContributionEntity entity) {
        return new OrderContribution(
                entity.getFestivalGoerId(),
                new TokenCost(entity.getDrinkTokens(), entity.getFoodTokens())
        );
    }

    default OrderContributionEntity toEntity(OrderContribution contribution) {
        return new OrderContributionEntity(
                contribution.festivalGoerId(),
                contribution.contributedTokens().drinkTokens(),
                contribution.contributedTokens().foodTokens()
        );
    }

    @Mapping(target = "drinkTokenCost", source = "totalCost.drinkTokens")
    @Mapping(target = "foodTokenCost", source = "totalCost.foodTokens")
    OrderItemEntity toEntity(OrderLine orderLine);
}
