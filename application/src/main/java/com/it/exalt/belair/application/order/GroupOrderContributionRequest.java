package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.GroupOrderContributionCommand;
import com.it.exalt.belair.domain.order.TokenCost;

public record GroupOrderContributionRequest(
        String festivalGoerId,
        int drinkTokens,
        int foodTokens
) {

    public GroupOrderContributionCommand toCommand() {
        return new GroupOrderContributionCommand(
                festivalGoerId,
                new TokenCost(drinkTokens, foodTokens)
        );
    }
}
