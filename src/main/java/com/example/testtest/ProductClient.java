package com.example.testtest;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductClient {
    private final RestClient restClient;

    public void decrease(int productId, int quantity, Long price) {
      restClient.put()
        .uri("/api/products/{id}/decrease", productId)
        .body(new ProductDecreaseRequest(quantity, price))
        .retrieve()
        .toBodilessEntity();
    }
  
    public void increase(int productId, int quantity, Long price) {
      restClient.put()
        .uri("/api/products/{id}/increase", productId)
        .body(new ProductDecreaseRequest(quantity, price))
        .retrieve()
        .toBodilessEntity();
    }
}
