package com.hotwax.ecommerce_order_api.dto;

import lombok.Data;

@Data
public class UpdateOrderRequest {

    private Long shippingContactMechId;
    private Long billingContactMechId;
}