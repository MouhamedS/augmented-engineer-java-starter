package com.exalt.belair.buvette;

import com.it.exalt.belair.infrastructure.order.persistence.CatalogItemEntity;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication(scanBasePackages = {
        "com.exalt.belair.buvette",
        "com.it.exalt.belair.application",
        "com.it.exalt.belair.infrastructure"
})
@EntityScan(basePackageClasses = CatalogItemEntity.class)
public class BuvetteApplication {

    public static void main(String[] args) {
        SpringApplication.run(BuvetteApplication.class, args);
    }
}
