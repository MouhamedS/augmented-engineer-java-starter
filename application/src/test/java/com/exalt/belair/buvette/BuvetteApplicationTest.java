package com.exalt.belair.buvette;

import com.it.exalt.belair.domain.order.PlaceOrderUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThat;

class BuvetteApplicationTest extends PostgreSqlApplicationTest {

    @MockitoBean
    private PlaceOrderUseCase placeOrderUseCase;

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void contextLoads() {
        assertThat(applicationContext).isNotNull();
    }
}
