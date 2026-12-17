package com.it.exalt.belair.domain.order;

import java.util.List;

public record PlaceGroupOrderCommand(
        List<OrderItemCommand> items,
        List<GroupOrderContributionCommand> contributions
) {

    public PlaceGroupOrderCommand {
        items = List.copyOf(items);
        contributions = List.copyOf(contributions);
        if (items.isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one item");
        }
        if (contributions.isEmpty()) {
            throw new IllegalArgumentException("A group order must contain at least one contribution");
        }
    }
}
