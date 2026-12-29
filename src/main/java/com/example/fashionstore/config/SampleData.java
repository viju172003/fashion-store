package com.example.fashionstore.config;

import com.example.fashionstore.model.Product;
import com.example.fashionstore.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.math.BigDecimal;

@Configuration
public class SampleData {
    @Bean CommandLineRunner seed(ProductRepository repo) {
        return args -> {
            if (repo.count() > 0) return;
            repo.save(new Product("Blue jeans", "Straight fit denim", new BigDecimal("1599"), 9, "Western"));
            repo.save(new Product("Satin top", "Soft drape blouse", new BigDecimal("899"), 9, "Western"));
            repo.save(new Product("Anarkali dress", "Flowing festive wear", new BigDecimal("2499"), 6, "Ethnic"));
            repo.save(new Product("Lehenga choli", "Embroidered, for weddings", new BigDecimal("4999"), 4, "Ethnic"));
            repo.save(new Product("Salwar suit", "Cotton, with dupatta", new BigDecimal("1799"), 8, "Ethnic"));
            repo.save(new Product("Maxi dress", "Long and light", new BigDecimal("1599"), 7, "Western"));
            repo.save(new Product("Party gown", "Satin evening gown", new BigDecimal("3499"), 3, "Western"));
            repo.save(new Product("A-line dress", "Knee length, office ready", new BigDecimal("1199"), 10, "Western"));
            repo.save(new Product("Wrap dress", "Printed, tie waist", new BigDecimal("1399"), 8, "Western"));
            repo.save(new Product("Denim dress", "Button front, casual", new BigDecimal("1699"), 6, "Western"));
            repo.save(new Product("Banarasi saree", "Rich woven border", new BigDecimal("5499"), 4, "Ethnic"));
            repo.save(new Product("Sharara set", "Festive three piece", new BigDecimal("2999"), 5, "Ethnic"));
            repo.save(new Product("Heritage leather watch", "Roman dial, tan strap", new BigDecimal("1999"), 10, "Watches"));
            repo.save(new Product("Rose gold mesh watch", "Pink dial, mesh band", new BigDecimal("2799"), 6, "Watches"));
            repo.save(new Product("Pulse smart watch", "Square screen, sport strap", new BigDecimal("3999"), 7, "Watches"));
            repo.save(new Product("Block heels", "Comfortable party wear", new BigDecimal("1299"), 8, "Footwear"));
            repo.save(new Product("Running shoes", "Light and cushioned", new BigDecimal("2199"), 9, "Footwear"));
            repo.save(new Product("Formal shoes", "Black, lace up", new BigDecimal("2499"), 5, "Footwear"));
            repo.save(new Product("Cotton kurta", "Block printed indigo cotton", new BigDecimal("899"), 10, "Ethnic"));
            repo.save(new Product("Silk saree", "Mysore silk with zari border", new BigDecimal("6499"), 3, "Ethnic"));
            repo.save(new Product("Denim jacket", "Classic blue, regular fit", new BigDecimal("1999"), 5, "Western"));
            repo.save(new Product("Summer dress", "Light floral midi", new BigDecimal("1299"), 7, "Western"));
            repo.save(new Product("Linen shirt", "Breathable, full sleeve", new BigDecimal("1099"), 12, "Western"));
            repo.save(new Product("White sneakers", "Everyday comfort", new BigDecimal("1499"), 8, "Footwear"));
            repo.save(new Product("Leather sandals", "Hand stitched", new BigDecimal("799"), 9, "Footwear"));
            repo.save(new Product("Tote bag", "Roomy canvas", new BigDecimal("499"), 15, "Accessories"));
        };
    }
}
