package com.hotwax.ecommerce_order_api.dto;

import lombok.Data;

@Data
public class OrderItemResponse {

    private Long orderItemSeqId;
    private Long productId;
    private String productName;
    private int quantity;
    private String status;
}
