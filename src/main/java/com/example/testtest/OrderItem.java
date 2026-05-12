package com.example.testtest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int productId;
    private int quantity;
    private Long price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    public OrderItem(int productId, int quantity, Long price) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }
}
