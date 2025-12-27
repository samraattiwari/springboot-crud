package com.hotwax.ecommerce_order_api.service;

import com.hotwax.ecommerce_order_api.dto.CreateOrderRequest;
import com.hotwax.ecommerce_order_api.dto.OrderResponse;
import com.hotwax.ecommerce_order_api.dto.UpdateOrderRequest;
import com.hotwax.ecommerce_order_api.dto.OrderItemRequest;
import com.hotwax.ecommerce_order_api.dto.UpdateOrderItemRequest;




public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrderById(Long orderId);

    OrderResponse updateOrder(Long orderId, UpdateOrderRequest request);
    void deleteOrder(Long orderId);
    OrderResponse addOrderItem(Long orderId, OrderItemRequest request);
    OrderResponse updateOrderItem(Long orderId, Long orderItemSeqId, UpdateOrderItemRequest request);

}
