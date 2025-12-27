package com.hotwax.ecommerce_order_api.repository;

import com.hotwax.ecommerce_order_api.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
