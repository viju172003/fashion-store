package com.example.fashionstore.model;

import jakarta.persistence.*;

@Entity @Table(name = "cart_items")
public class CartItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Long userId;
    private Long productId;
    private int quantity;

    protected CartItem() {}
    public CartItem(Long userId, Long productId) { this.userId = userId; this.productId = productId; }
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
