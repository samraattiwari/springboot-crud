package com.hotwax.ecommerce_order_api.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class CreateOrderRequest {

    private LocalDate orderDate;
    private Long customerId;
    private Long shippingContactMechId;
    private Long billingContactMechId;

    private List<OrderItemRequest> items;
}
