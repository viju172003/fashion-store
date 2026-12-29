package com.example.fashionstore.service;

import com.example.fashionstore.model.*;
import com.example.fashionstore.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ShopService {
    private final ProductRepository products;
    private final CartItemRepository cart;
    private final OrderRepository orders;

    public ShopService(ProductRepository products, CartItemRepository cart, OrderRepository orders) {
        this.products = products; this.cart = cart; this.orders = orders;
    }
    public record CartLine(Long productId, String name, BigDecimal price, int quantity) {}

    public List<CartLine> getCart(Long userId) {
        return cart.findByUserId(userId).stream()
                .flatMap(i -> products.findById(i.getProductId()).stream()
                        .map(p -> new CartLine(p.getId(), p.getName(), p.getPrice(), i.getQuantity())))
                .toList();
    }
    public void addToCart(Long userId, Long productId) {
        Product p = find(productId);
        CartItem item = cart.findByUserIdAndProductId(userId, productId).orElseGet(() -> new CartItem(userId, productId));
        if (item.getQuantity() >= p.getStock()) throw error("No more " + p.getName() + " in stock");
        item.setQuantity(item.getQuantity() + 1);
        cart.save(item);
    }
    public void removeItem(Long userId, Long productId) {
        cart.findByUserIdAndProductId(userId, productId).ifPresent(cart::delete);
    }
    public void decrease(Long userId, Long productId) {
        cart.findByUserIdAndProductId(userId, productId).ifPresent(i -> {
            if (i.getQuantity() > 1) i.setQuantity(i.getQuantity() - 1);
            else cart.delete(i);
        });
    }
    public Order placeOrder(Long userId) {
        List<CartLine> lines = getCart(userId);
        if (lines.isEmpty()) throw error("Your cart is empty");
        BigDecimal total = BigDecimal.ZERO;
        for (CartLine l : lines) {
            Product p = find(l.productId());
            if (l.quantity() > p.getStock()) throw error("Not enough stock for " + p.getName());
            p.setStock(p.getStock() - l.quantity());
            total = total.add(p.getPrice().multiply(BigDecimal.valueOf(l.quantity())));
        }
        cart.deleteAll(cart.findByUserId(userId));
        return orders.save(new Order(userId, total));
    }
    public List<Order> getOrders(Long userId) { return orders.findByUserId(userId); }

    private Product find(Long id) {
        return products.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }
    private ResponseStatusException error(String msg) { return new ResponseStatusException(HttpStatus.CONFLICT, msg); }
}
