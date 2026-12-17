package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.PlaceGroupOrderCommand;

import java.util.List;

public record CreateGroupOrderRequest(
        List<CreateOrderItemRequest> items,
        List<GroupOrderContributionRequest> contributions
) {

    public CreateGroupOrderRequest {
        items = List.copyOf(items);
        contributions = List.copyOf(contributions);
    }

    public PlaceGroupOrderCommand toCommand() {
        return new PlaceGroupOrderCommand(
                items.stream().map(CreateOrderItemRequest::toCommand).toList(),
                contributions.stream().map(GroupOrderContributionRequest::toCommand).toList()
        );
    }
}
