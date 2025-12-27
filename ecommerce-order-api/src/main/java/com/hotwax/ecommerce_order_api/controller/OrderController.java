package com.hotwax.ecommerce_order_api.controller;

import com.hotwax.ecommerce_order_api.dto.*;
import com.hotwax.ecommerce_order_api.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hotwax.ecommerce_order_api.dto.UpdateOrderItemRequest;




@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        return ResponseEntity.ok(orderService.createOrder(request));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable Long orderId,
            @RequestBody UpdateOrderRequest request) {

        return ResponseEntity.ok(orderService.updateOrder(orderId, request));
    }
    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long orderId) {

        orderService.deleteOrder(orderId);
        return ResponseEntity.ok("Order deleted successfully");
    }
    @PostMapping("/{orderId}/items")
    public ResponseEntity<OrderResponse> addItem(
            @PathVariable Long orderId,
            @RequestBody OrderItemRequest request) {

        return ResponseEntity.ok(orderService.addOrderItem(orderId, request));
    }
    @PutMapping("/{orderId}/items/{itemId}")
    public ResponseEntity<OrderResponse> updateItem(
            @PathVariable Long orderId,
            @PathVariable Long itemId,
            @RequestBody UpdateOrderItemRequest request) {

        return ResponseEntity.ok(orderService.updateOrderItem(orderId, itemId, request));
    }



}
