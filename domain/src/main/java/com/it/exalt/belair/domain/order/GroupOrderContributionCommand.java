package com.it.exalt.belair.domain.order;

public record GroupOrderContributionCommand(String festivalGoerId, TokenCost offeredTokens) {

    public GroupOrderContributionCommand {
        if (festivalGoerId == null || festivalGoerId.isBlank()) {
            throw new IllegalArgumentException("Festival goer ID must not be blank");
        }
        if (offeredTokens == null) {
            throw new IllegalArgumentException("Offered tokens must not be null");
        }
    }
}
