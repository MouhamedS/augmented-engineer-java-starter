package com.it.exalt.belair.application.order;

import com.it.exalt.belair.domain.order.CancelOrderUseCase;
import com.it.exalt.belair.domain.order.ItemCatalogPort;
import com.it.exalt.belair.domain.order.OrderPort;
import com.it.exalt.belair.domain.order.OrderReferenceGeneratorPort;
import com.it.exalt.belair.domain.order.PlaceGroupOrderUseCase;
import com.it.exalt.belair.domain.order.PlaceOrderUseCase;
import com.it.exalt.belair.domain.order.StockPort;
import com.it.exalt.belair.domain.order.TokenBalancePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderUseCaseConfiguration {

    @Bean
    public CancelOrderUseCase cancelOrderUseCase(
            OrderPort orderPort,
            TokenBalancePort tokenBalancePort
    ) {
        return new CancelOrderUseCase(orderPort, tokenBalancePort);
    }

    @Bean
    public PlaceOrderUseCase placeOrderUseCase(
            StockPort stockPort,
            OrderPort orderPort,
            ItemCatalogPort itemCatalogPort,
            TokenBalancePort tokenBalancePort,
            OrderReferenceGeneratorPort orderReferenceGeneratorPort
    ) {
        return new PlaceOrderUseCase(
                stockPort,
                orderPort,
                itemCatalogPort,
                tokenBalancePort,
                orderReferenceGeneratorPort
        );
    }

    @Bean
    public PlaceGroupOrderUseCase placeGroupOrderUseCase(
            StockPort stockPort,
            OrderPort orderPort,
            ItemCatalogPort itemCatalogPort,
            TokenBalancePort tokenBalancePort,
            OrderReferenceGeneratorPort orderReferenceGeneratorPort
    ) {
        return new PlaceGroupOrderUseCase(
                stockPort,
                orderPort,
                itemCatalogPort,
                tokenBalancePort,
                orderReferenceGeneratorPort
        );
    }
}
