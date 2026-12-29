package com.example.fashionstore.controller;

import com.example.fashionstore.model.*;
import com.example.fashionstore.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository products;
    public ProductController(ProductRepository products) { this.products = products; }
    public record NewProduct(String name, String description, BigDecimal price, int stock, String category) {}

    @GetMapping public List<Product> getAll() { return products.findAll(); }

    @PostMapping public Product create(@RequestBody NewProduct n) {
        if (n.name() == null || n.name().isBlank() || n.price() == null || n.price().signum() <= 0 || n.stock() < 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter a name, price and stock");
        return products.save(new Product(n.name(), n.description(), n.price(), n.stock(), n.category()));
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { products.deleteById(id); }
}
