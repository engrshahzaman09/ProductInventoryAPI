package com.example.ProductInventoryAPI.repository;

import com.example.ProductInventoryAPI.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  ProductRepository extends JpaRepository<Product, Long> {
}
