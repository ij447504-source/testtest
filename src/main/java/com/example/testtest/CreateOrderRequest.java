package com.example.testtest;

import java.util.List;

public record CreateOrderRequest(
  Integer userId,
  String address,
  List<OrderItemDTO> orderItems
) {
  public record OrderItemDTO(int productId, int quantity, Long price) {}
}
