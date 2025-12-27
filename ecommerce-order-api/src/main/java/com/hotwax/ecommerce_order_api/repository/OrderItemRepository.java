package com.hotwax.ecommerce_order_api.repository;

import com.hotwax.ecommerce_order_api.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
