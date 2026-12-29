package com.example.fashionstore.repository;

import com.example.fashionstore.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
