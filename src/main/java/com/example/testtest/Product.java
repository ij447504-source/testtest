package com.example.testtest;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "product_tb")
@NoArgsConstructor
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "product_name", nullable = false)
  private String productName;

  @Column(nullable = false)
  private int quantity;

  @Column(nullable = false)
  private Long price;

  public Product(String productName, int quantity, Long price) {
    this.productName = productName;
    this.quantity = quantity;
    this.price = price;
  }

  @Column(name = "created_at", nullable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;

  public void decreaseQuantity(int amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("quantity must be positive");
    }
    if (this.quantity < amount) {
      throw new IllegalArgumentException("재고 부족");
    }
    this.quantity -= amount;
  }

  public void increaseQuantity(int amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("quantity must be positive");
    }
    this.quantity += amount;
  }

  @PrePersist
  void prePersist() {
    LocalDateTime now = LocalDateTime.now();
    this.createdAt = now;
    this.updatedAt = now;
  }

  @PreUpdate
  void preUpdate() {
    this.updatedAt = LocalDateTime.now();
  }
}
