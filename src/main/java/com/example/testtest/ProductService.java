package com.example.testtest;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
  private final ProductRepository productRepository;

  public void decreaseQuantity(long productId, int quantity, Long price) {
    if (quantity <= 0) {
      throw new IllegalArgumentException("quantity must be positive");
    }
    if (price == null) {
      throw new IllegalArgumentException("price is required");
    }

    Product product =
        productRepository
            .findById(productId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "상품이 없습니다."));

    if (!price.equals(product.getPrice())) {
      throw new IllegalArgumentException("가격 불일치");
    }

    product.decreaseQuantity(quantity);
  }

  public void increaseQuantity(long productId, int quantity) {
    if (quantity <= 0) {
      throw new IllegalArgumentException("quantity must be positive");
    }

    Product product =
        productRepository
            .findById(productId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "상품이 없습니다."));

    product.increaseQuantity(quantity);
  }
}
