package com.hotwax.ecommerce_order_api.repository;

import com.hotwax.ecommerce_order_api.entity.OrderHeader;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderHeaderRepository extends JpaRepository<OrderHeader, Long> {
}
