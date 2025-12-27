package com.hotwax.ecommerce_order_api.dto;

import lombok.Data;

@Data
public class UpdateOrderItemRequest {

    private Integer quantity;
    private String status;
}
