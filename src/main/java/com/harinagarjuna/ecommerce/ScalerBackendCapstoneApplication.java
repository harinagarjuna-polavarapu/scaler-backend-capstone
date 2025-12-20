package com.harinagarjuna.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ScalerBackendCapstoneApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScalerBackendCapstoneApplication.class, args);
    }

}