package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.OrderPort;
import com.it.exalt.belair.domain.order.PlaceOrderUseCase;
import com.it.exalt.belair.domain.order.StockPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderUseCaseConfiguration {

    @Bean
    public PlaceOrderUseCase placeOrderUseCase(StockPort stockPort, OrderPort orderPort) {
        return new PlaceOrderUseCase(stockPort, orderPort);
    }
}
