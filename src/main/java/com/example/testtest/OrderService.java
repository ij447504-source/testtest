package com.example.testtest;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public void createOrder(int userId, List<CreateOrderRequest.OrderItemDTO> orderItems, String address) {
        // 1. Initial order creation (Transaction 1)
        Order order = saveInitialOrder(userId, orderItems, address);

        try {
            // 2. External REST call
            for (CreateOrderRequest.OrderItemDTO itemDto : orderItems) {
                productClient.decrease(itemDto.productId(), itemDto.quantity(), itemDto.price());
            }
            // 3. Update to COMPLETED (Transaction 2)
            updateOrderStatus(order.getId(), OrderStatus.COMPLETED);
        } catch (Exception e) {
            // 4. Compensation: Update to FAILED (Transaction 3)
            updateOrderStatus(order.getId(), OrderStatus.FAILED);
            throw new RuntimeException("Order failed, status updated to FAILED", e);
        }
    }

    @Transactional
    public Order saveInitialOrder(int userId, List<CreateOrderRequest.OrderItemDTO> orderItems, String address) {
        Order order = new Order(userId, address);
        for (CreateOrderRequest.OrderItemDTO itemDto : orderItems) {
            OrderItem orderItem = new OrderItem(itemDto.productId(), itemDto.quantity(), itemDto.price());
            order.addOrderItem(orderItem);
        }
        return orderRepository.save(order);
    }

    @Transactional
    public void updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        orderRepository.save(order);
    }
}
