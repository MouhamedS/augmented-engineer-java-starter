package com.it.exalt.belair.application.order;

import com.exalt.belair.buvette.PostgreSqlApplicationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import static org.assertj.core.api.Assertions.assertThat;

class GroupOrderPlacementIT extends PostgreSqlApplicationTest {

    private static final String GROUP_ORDER_REQUEST = """
            {
              "items": [
                {"itemName": "Mojito", "quantity": 1}
              ],
              "contributions": [
                {"festivalGoerId": "festival-goer-123", "drinkTokens": 1, "foodTokens": 0},
                {"festivalGoerId": "festival-goer-456", "drinkTokens": 1, "foodTokens": 0}
              ]
            }
            """;

    private static final String INSUFFICIENT_GROUP_ORDER_REQUEST = """
            {
              "items": [
                {"itemName": "Mojito", "quantity": 1}
              ],
              "contributions": [
                {"festivalGoerId": "festival-goer-123", "drinkTokens": 1, "foodTokens": 0}
              ]
            }
            """;

    @Autowired
    private MockMvcTester mockMvcTester;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @Sql("/sql/group-order-accepted.sql")
    void givenSufficientContributions_whenSubmittingGroupOrder_thenPersistsOneOrderAndBothDebits() {
        MvcTestResult response = submitGroupOrder();

        assertThat(response)
                .hasStatus(HttpStatus.CREATED)
                .bodyJson()
                .extractingPath("$.status")
                .isEqualTo("PENDING");
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM orders", Long.class)).isEqualTo(1L);
        assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM order_contributions",
                Long.class
        )).isEqualTo(2L);
        assertThat(tokenBalanceOf("festival-goer-123")).isZero();
        assertThat(tokenBalanceOf("festival-goer-456")).isZero();
    }

    @Test
    @Sql("/sql/group-order-accepted.sql")
    void givenGroupOrder_whenCancelling_thenRefundsEachContributor() {
        MvcTestResult creationResponse = submitGroupOrder();
        assertThat(creationResponse).hasStatus(HttpStatus.CREATED);

        MvcTestResult cancellationResponse = mockMvcTester.delete()
                .uri("/api/orders/ORDER-00000001")
                .exchange();

        assertThat(cancellationResponse).hasStatus(HttpStatus.NO_CONTENT);
        assertThat(tokenBalanceOf("festival-goer-123")).isEqualTo(1);
        assertThat(tokenBalanceOf("festival-goer-456")).isEqualTo(1);
    }

    @Test
    @Sql("/sql/group-order-accepted.sql")
    void givenInsufficientPooledContributions_whenSubmitting_thenPersistsNoOrderOrDebit() {
        MvcTestResult response = mockMvcTester.post()
                .uri("/api/group-orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(INSUFFICIENT_GROUP_ORDER_REQUEST)
                .exchange();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM orders", Long.class)).isZero();
        assertThat(tokenBalanceOf("festival-goer-123")).isEqualTo(1);
        assertThat(tokenBalanceOf("festival-goer-456")).isEqualTo(1);
    }

    @Test
    @Sql("/sql/group-order-insufficient-contributor-balance.sql")
    void givenContributorCannotCoverAllocatedShare_whenSubmitting_thenRollsBackEarlierDebits() {
        MvcTestResult response = submitGroupOrder();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM orders", Long.class)).isZero();
        assertThat(tokenBalanceOf("festival-goer-123")).isEqualTo(1);
        assertThat(tokenBalanceOf("festival-goer-456")).isZero();
    }

    private MvcTestResult submitGroupOrder() {
        return mockMvcTester.post()
                .uri("/api/group-orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(GROUP_ORDER_REQUEST)
                .exchange();
    }

    private Integer tokenBalanceOf(String festivalGoerId) {
        return jdbcTemplate.queryForObject(
                "SELECT drink_tokens FROM festival_goer_token_balances WHERE festival_goer_id = ?",
                Integer.class,
                festivalGoerId
        );
    }
}
