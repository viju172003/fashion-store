package com.example.fashionstore.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Long userId;
    private LocalDateTime orderDate;
    private String status;
    private BigDecimal totalAmount;

    protected Order() {}
    public Order(Long userId, BigDecimal totalAmount) { this.userId = userId; this.totalAmount = totalAmount; }
    @PrePersist void onCreate() { orderDate = LocalDateTime.now(); status = "PLACED"; }
    public Long getId() { return id; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public String getStatus() { return status; }
    public BigDecimal getTotalAmount() { return totalAmount; }
}
