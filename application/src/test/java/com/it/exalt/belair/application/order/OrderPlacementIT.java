package com.it.exalt.belair.application.order;

import com.exalt.belair.buvette.PostgreSqlApplicationTest;
import com.it.exalt.belair.application.testutil.JsonTestUtils;
import org.assertj.db.type.AssertDbConnection;
import org.assertj.db.type.AssertDbConnectionFactory;
import org.assertj.db.type.Changes;
import org.assertj.db.type.SchemaMetaDataMode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import java.io.IOException;
import javax.sql.DataSource;

import static org.assertj.core.api.Assertions.assertThat;

class OrderPlacementIT extends PostgreSqlApplicationTest {

    private static final String FESTIVAL_GOER_ID = "festival-goer-123";

    @Autowired
    private MockMvcTester mockMvcTester;

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private AssertDbConnection assertDbConnection;

    @BeforeEach
    void createAssertDbConnection() {
        assertDbConnection = AssertDbConnectionFactory.of(dataSource)
                .schemaMetaDataMode(SchemaMetaDataMode.STATIC)
                .create();
    }

    @Test
    @Sql("/sql/order-placement-accepted.sql")
    void givenAvailableItems_whenPlacingOrder_thenPersistsOrderStockAndTokenChangesTogether() throws IOException {
        Changes changes = assertDbConnection.changes().build();
        changes.setStartPointNow();
        MvcTestResult response = placeOrder(
                """
                        {"itemName":"Mojito","quantity":2},
                        {"itemName":"Sandwich","quantity":1}
                        """
        );
        changes.setEndPointNow();
        assertThat(response)
                .hasStatus(HttpStatus.CREATED)
                .bodyJson()
                .isEqualTo(JsonTestUtils.retrieveJson("responses/order-placement-created.json"));
        assertThat(changes).hasNumberOfChanges(6)
                .changeOfCreationOnTable("orders")
                .column("status")
                .hasValues(null, "PENDING")
                .changeOfCreationOnTable("order_items")
                .column("item_name")
                .hasValues(null, "Mojito")
                .changeOfCreationOnTable("order_items", 1)
                .column("item_name")
                .hasValues(null, "Sandwich")
                .changeOnTableWithPks("catalog_items", "Mojito")
                .isModification()
                .column("stock_quantity")
                .hasValues(5, 3)
                .changeOnTableWithPks("catalog_items", "Sandwich")
                .isModification()
                .column("stock_quantity")
                .hasValues(4, 3)
                .changeOnTableWithPks(
                        "festival_goer_token_balances",
                        FESTIVAL_GOER_ID
                )
                .isModification()
                .column("drink_tokens")
                .hasValues(10, 6)
                .changeOnTableWithPks(
                        "festival_goer_token_balances",
                        FESTIVAL_GOER_ID
                )
                .column("food_tokens")
                .hasValues(8, 5);
    }

    @Test
    @Sql("/sql/order-placement-out-of-stock.sql")
    void givenUnavailableItem_whenPlacingOrder_thenPersistsNoOrderOrPartialDeductions() {
        Changes changes = assertDbConnection.changes().build();
        changes.setStartPointNow();
        MvcTestResult response = placeOrder(
                """
                        {"itemName":"Mojito","quantity":1},
                        {"itemName":"Sandwich","quantity":1}
                        """
        );
        changes.setEndPointNow();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
        assertThat(changes).hasNumberOfChanges(0);
    }

    @Test
    @Sql("/sql/order-placement-insufficient-aggregate-stock.sql")
    void givenStockRunsOutDuringReservation_whenPlacingOrder_thenRollsBackAllDeductions() {
        Changes changes = assertDbConnection.changes().build();
        changes.setStartPointNow();
        MvcTestResult response = placeOrder(
                """
                        {"itemName":"Mojito","quantity":2},
                        {"itemName":"Mojito","quantity":2}
                        """
        );
        changes.setEndPointNow();

        assertThat(response).hasStatus(HttpStatus.CONFLICT);
        assertThat(changes).hasNumberOfChanges(0);
    }

    @Test
    @Sql("/sql/cancel-order-unacknowledged.sql")
    void givenUnacknowledgedOrder_whenCancelling_thenPersistsCancellationAndTokenRefund() {
        Changes changes = assertDbConnection.changes().build();
        changes.setStartPointNow();

        MvcTestResult response = mockMvcTester.delete()
                .uri("/api/orders/ORDER-CANCEL-123")
                .exchange();

        changes.setEndPointNow();
        assertThat(response).hasStatus(HttpStatus.NO_CONTENT);
        assertThat(changes).hasNumberOfChanges(2);
        String persistedOrderStatus = jdbcTemplate.queryForObject(
                "SELECT status FROM orders WHERE order_reference = ?",
                String.class,
                "ORDER-CANCEL-123"
        );
        Integer refundedDrinkTokens = jdbcTemplate.queryForObject(
                "SELECT drink_tokens FROM festival_goer_token_balances WHERE festival_goer_id = ?",
                Integer.class,
                "festival-goer-cancel-123"
        );
        Integer unchangedFoodTokens = jdbcTemplate.queryForObject(
                "SELECT food_tokens FROM festival_goer_token_balances WHERE festival_goer_id = ?",
                Integer.class,
                "festival-goer-cancel-123"
        );
        assertThat(persistedOrderStatus).isEqualTo("CANCELLED");
        assertThat(refundedDrinkTokens).isEqualTo(10);
        assertThat(unchangedFoodTokens).isEqualTo(8);
    }

    @Test
    @Sql("/sql/cancel-order-acknowledged.sql")
    void givenAcknowledgedOrder_whenCancelling_thenLeavesOrderAndTokenBalanceUnchanged() {
        Changes changes = assertDbConnection.changes().build();
        changes.setStartPointNow();

        MvcTestResult response = mockMvcTester.delete()
                .uri("/api/orders/ORDER-CANCEL-123")
                .exchange();

        changes.setEndPointNow();
        assertThat(response).hasStatus(HttpStatus.CONFLICT);
        assertThat(changes).hasNumberOfChanges(0);
        String unchangedOrderStatus = jdbcTemplate.queryForObject(
                "SELECT status FROM orders WHERE order_reference = ?",
                String.class,
                "ORDER-CANCEL-123"
        );
        Integer unchangedDrinkTokens = jdbcTemplate.queryForObject(
                "SELECT drink_tokens FROM festival_goer_token_balances WHERE festival_goer_id = ?",
                Integer.class,
                "festival-goer-cancel-123"
        );
        Integer unchangedFoodTokens = jdbcTemplate.queryForObject(
                "SELECT food_tokens FROM festival_goer_token_balances WHERE festival_goer_id = ?",
                Integer.class,
                "festival-goer-cancel-123"
        );
        assertThat(unchangedOrderStatus).isEqualTo("ACKNOWLEDGED");
        assertThat(unchangedDrinkTokens).isEqualTo(6);
        assertThat(unchangedFoodTokens).isEqualTo(8);
    }

    private MvcTestResult placeOrder(String itemsJson) {
        String requestBody = """
                {
                  "festivalGoerId": "%s",
                  "items": [%s]
                }
                """.formatted(FESTIVAL_GOER_ID, itemsJson);
        return mockMvcTester.post()
                .uri("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody)
                .exchange();
    }
}
