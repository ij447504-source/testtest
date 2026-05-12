package com.example.testtest;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class OrderIntegrationTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    @DisplayName("시나리오 1: 정상적인 상품 구매 시 재고 감소 확인")
    void testSuccessfulOrder() {
        // Given: 초기 재고가 10개인 상품 저장
        Product product = productRepository.save(new Product("Test Product", 10, 1000L));
        CreateOrderRequest.OrderItemDTO item = new CreateOrderRequest.OrderItemDTO(product.getId().intValue(), 2, 1000L);
        
        // When: 2개 구매 요청
        orderService.createOrder(1, List.of(item), "Seoul");

        // Then: 재고가 8개로 감소하고 주문 상태가 COMPLETED여야 함
        Product updatedProduct = productRepository.findById(product.getId()).orElseThrow();
        assertThat(updatedProduct.getQuantity()).isEqualTo(8);

        List<Order> orders = orderRepository.findAll();
        Order lastOrder = orders.stream()
                .filter(o -> o.getUserId() == 1 && "Seoul".equals(o.getAddress()))
                .findFirst()
                .orElseThrow();
        assertThat(lastOrder.getStatus()).isEqualTo(OrderStatus.COMPLETED);
    }

    @Test
    @DisplayName("시나리오 2: 재고 부족 시 구매 실패 및 보상 트랜잭션(FAILED 상태 변경) 확인")
    void testInsufficientStockCompensation() {
        // Given: 재고가 1개인 상품 저장
        Product product = productRepository.save(new Product("Low Stock Product", 1, 1000L));
        CreateOrderRequest.OrderItemDTO item = new CreateOrderRequest.OrderItemDTO(product.getId().intValue(), 5, 1000L); // 5개 요청 (재고 부족)
        
        // When: 구매 요청 (재고 부족으로 예외 발생 예상)
        try {
            orderService.createOrder(1, List.of(item), "Incheon");
        } catch (Exception e) {
            // Expected
            System.out.println("Expected exception: " + e.getMessage());
        }

        // Then: 재고는 그대로 1개여야 하고, 주문 상태는 FAILED로 변경되어야 함
        Product updatedProduct = productRepository.findById(product.getId()).orElseThrow();
        assertThat(updatedProduct.getQuantity()).isEqualTo(1);

        List<Order> orders = orderRepository.findAll();
        Order lastOrder = orders.stream()
                .filter(o -> o.getUserId() == 1 && "Incheon".equals(o.getAddress()))
                .findFirst()
                .orElseThrow();
        assertThat(lastOrder.getStatus()).isEqualTo(OrderStatus.FAILED);
    }
}
