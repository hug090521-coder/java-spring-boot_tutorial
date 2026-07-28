package com.tutorial.apidemo.Spring.Boot.Tutorial.repositoris;

import com.tutorial.apidemo.Spring.Boot.Tutorial.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// JpaRepository<Product, Long>  // 1 Product là kiểu của thực thể đấy, Long là kiểu của khoá chính (id)
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByProductName(String productName);
}
