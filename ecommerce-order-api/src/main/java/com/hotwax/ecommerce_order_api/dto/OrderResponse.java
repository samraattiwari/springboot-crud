package com.hotwax.ecommerce_order_api.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class OrderResponse {

    private Long orderId;
    private LocalDate orderDate;

    private Long customerId;
    private String customerName;

    private Long shippingContactId;
    private String shippingAddress;

    private Long billingContactId;
    private String billingAddress;

    private List<OrderItemResponse> items;
}
