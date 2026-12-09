package com.example.demo.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByOrderByUnitPriceAsc();
    List<Product> findByCategoryId(Integer categoryId);
    Page<Product> findByProductNameContainingIgnoreCase(String productName, Pageable pageable);
}