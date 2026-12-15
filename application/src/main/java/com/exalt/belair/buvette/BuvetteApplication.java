package com.exalt.belair.buvette;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "com.exalt.belair.buvette",
        "com.it.exalt.belair.application"
})
public class BuvetteApplication {

    public static void main(String[] args) {
        SpringApplication.run(BuvetteApplication.class, args);
    }
}
