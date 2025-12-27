package com.hotwax.ecommerce_order_api.repository;

import com.hotwax.ecommerce_order_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
