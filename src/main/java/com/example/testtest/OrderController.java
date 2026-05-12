package com.example.testtest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

  @PostMapping("/simple")
  public ResponseEntity<?> create(@RequestBody CreateOrderRequest dto) {
    int userId = (dto.userId() == null) ? 1 : dto.userId();
    orderService.createOrder(userId, dto.orderItems(), dto.address());
    return ResponseEntity.ok().build();
  }
}
