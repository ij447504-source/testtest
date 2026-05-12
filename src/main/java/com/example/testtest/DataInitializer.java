package com.example.testtest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.save(new Product("Notebook", 10, 1000000L));
                productRepository.save(new Product("Mouse", 50, 20000L));
                productRepository.save(new Product("Keyboard", 30, 50000L));
            }
        };
    }
}
