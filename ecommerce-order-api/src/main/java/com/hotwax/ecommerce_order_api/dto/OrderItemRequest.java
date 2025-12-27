package com.hotwax.ecommerce_order_api.dto;

import lombok.Data;

@Data
public class OrderItemRequest {
    private Long productId;
    private int quantity;
    private String status;
}
