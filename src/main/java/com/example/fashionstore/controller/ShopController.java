package com.example.fashionstore.controller;

import com.example.fashionstore.model.*;
import com.example.fashionstore.service.*;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ShopController {
    private final UserService users;
    private final ShopService shop;
    public ShopController(UserService users, ShopService shop) { this.users = users; this.shop = shop; }
    public record RegisterRequest(String fullName, String email, String password) {}

    @PostMapping("/auth/register") public User register(@RequestBody RegisterRequest r) {
        return users.register(r.fullName(), r.email(), r.password());
    }
    @GetMapping("/auth/me") public User me(Principal p) { return users.byEmail(p.getName()); }
    @GetMapping("/cart") public List<ShopService.CartLine> cart(Principal p) { return shop.getCart(id(p)); }
    @PostMapping("/cart/{productId}") public void add(Principal p, @PathVariable Long productId) { shop.addToCart(id(p), productId); }
    @DeleteMapping("/cart/{productId}") public void remove(Principal p, @PathVariable Long productId) { shop.removeItem(id(p), productId); }
    @PostMapping("/cart/{productId}/decrease") public void decrease(Principal p, @PathVariable Long productId) { shop.decrease(id(p), productId); }
    @PostMapping("/orders") public Order order(Principal p) { return shop.placeOrder(id(p)); }
    @GetMapping("/orders") public List<Order> orders(Principal p) { return shop.getOrders(id(p)); }

    private Long id(Principal p) { return users.byEmail(p.getName()).getId(); }
}
