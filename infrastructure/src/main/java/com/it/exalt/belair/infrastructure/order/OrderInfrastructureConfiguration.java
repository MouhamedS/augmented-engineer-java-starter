package com.it.exalt.belair.infrastructure.order;

import com.it.exalt.belair.domain.order.ItemCatalogPort;
import com.it.exalt.belair.domain.order.OrderPort;
import com.it.exalt.belair.domain.order.OrderReferenceGeneratorPort;
import com.it.exalt.belair.domain.order.StockPort;
import com.it.exalt.belair.domain.order.TokenBalancePort;
import com.it.exalt.belair.infrastructure.order.persistence.CatalogItemJpaRepository;
import com.it.exalt.belair.infrastructure.order.persistence.FestivalGoerTokenBalanceJpaRepository;
import com.it.exalt.belair.infrastructure.order.persistence.OrderEntityMapper;
import com.it.exalt.belair.infrastructure.order.persistence.OrderJpaRepository;
import com.it.exalt.belair.infrastructure.order.persistence.OrderReferenceJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackageClasses = OrderJpaRepository.class)
public class OrderInfrastructureConfiguration {

    @Bean
    public ItemCatalogPort itemCatalogPort(
            CatalogItemJpaRepository repository,
            OrderEntityMapper mapper
    ) {
        return new JpaItemCatalogAdapter(repository, mapper);
    }

    @Bean
    public StockPort stockPort(CatalogItemJpaRepository repository) {
        return new JpaStockAdapter(repository);
    }

    @Bean
    public TokenBalancePort tokenBalancePort(FestivalGoerTokenBalanceJpaRepository repository) {
        return new JpaTokenBalanceAdapter(repository);
    }

    @Bean
    public OrderPort orderPort(OrderJpaRepository repository, OrderEntityMapper mapper) {
        return new JpaOrderAdapter(repository, mapper);
    }

    @Bean
    public OrderReferenceGeneratorPort orderReferenceGeneratorPort(OrderReferenceJpaRepository repository) {
        return new JpaOrderReferenceGeneratorAdapter(repository);
    }
}
