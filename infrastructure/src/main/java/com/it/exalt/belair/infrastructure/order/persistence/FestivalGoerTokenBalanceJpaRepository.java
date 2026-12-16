package com.it.exalt.belair.infrastructure.order.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface FestivalGoerTokenBalanceJpaRepository
        extends JpaRepository<FestivalGoerTokenBalanceEntity, String> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
            UPDATE FestivalGoerTokenBalanceEntity balance
            SET balance.drinkTokens = balance.drinkTokens - :drinkTokens,
                balance.foodTokens = balance.foodTokens - :foodTokens
            WHERE balance.festivalGoerId = :festivalGoerId
              AND balance.drinkTokens >= :drinkTokens
              AND balance.foodTokens >= :foodTokens
            """)
    int debitIfSufficient(
            @Param("festivalGoerId") String festivalGoerId,
            @Param("drinkTokens") int drinkTokens,
            @Param("foodTokens") int foodTokens
    );

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
            UPDATE FestivalGoerTokenBalanceEntity balance
            SET balance.drinkTokens = balance.drinkTokens + :drinkTokens,
                balance.foodTokens = balance.foodTokens + :foodTokens
            WHERE balance.festivalGoerId = :festivalGoerId
            """)
    int refund(
            @Param("festivalGoerId") String festivalGoerId,
            @Param("drinkTokens") int drinkTokens,
            @Param("foodTokens") int foodTokens
    );
}
