package com.example.testtest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

  private final ProductService productService;

  @PutMapping("/{id}/decrease")
  public ResponseEntity<Void> decrease(
      @PathVariable long id, @RequestBody ProductDecreaseRequest request) {
    productService.decreaseQuantity(id, request.quantity(), request.price());
    return ResponseEntity.ok().build();
  }

  @PutMapping("/{id}/increase")
  public ResponseEntity<Void> increase(@PathVariable long id, @RequestBody QuantityRequest request) {
    productService.increaseQuantity(id, request.quantity());
    return ResponseEntity.ok().build();
  }
}

