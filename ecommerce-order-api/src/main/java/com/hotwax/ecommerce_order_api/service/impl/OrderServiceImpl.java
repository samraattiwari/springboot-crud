package com.hotwax.ecommerce_order_api.service.impl;

import com.hotwax.ecommerce_order_api.dto.*;
import com.hotwax.ecommerce_order_api.entity.*;
import com.hotwax.ecommerce_order_api.repository.*;
import com.hotwax.ecommerce_order_api.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CustomerRepository customerRepository;
    private final ContactMechRepository contactMechRepository;
    private final ProductRepository productRepository;
    private final OrderHeaderRepository orderHeaderRepository;
    private final OrderItemRepository orderItemRepository;

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        // Validate Customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Validate Shipping
        ContactMech shipping = contactMechRepository.findById(request.getShippingContactMechId())
                .orElseThrow(() -> new RuntimeException("Shipping Address not found"));

        // Validate Billing
        ContactMech billing = contactMechRepository.findById(request.getBillingContactMechId())
                .orElseThrow(() -> new RuntimeException("Billing Address not found"));

        // Create Order Header
        OrderHeader order = new OrderHeader();
        order.setOrderDate(request.getOrderDate());
        order.setCustomer(customer);
        order.setShippingContact(shipping);
        order.setBillingContact(billing);

        order = orderHeaderRepository.save(order);

        // Save Order Items
        for (OrderItemRequest itemReq : request.getItems()) {

            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + itemReq.getProductId()));

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setStatus(itemReq.getStatus());

            orderItemRepository.save(item);
        }

        // Reload order with items
        order = orderHeaderRepository.findById(order.getOrderId()).get();

        // Convert to Response DTO
        return mapToResponse(order);
    }
    @Override
    public OrderResponse getOrderById(Long orderId) {

        OrderHeader order = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        return mapToResponse(order);
    }
    @Override
    public OrderResponse updateOrder(Long orderId, UpdateOrderRequest request) {

        // Find Order
        OrderHeader order = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Validate Shipping
        ContactMech shipping = contactMechRepository.findById(request.getShippingContactMechId())
                .orElseThrow(() -> new RuntimeException("Shipping Address not found"));

        // Validate Billing
        ContactMech billing = contactMechRepository.findById(request.getBillingContactMechId())
                .orElseThrow(() -> new RuntimeException("Billing Address not found"));

        // Update
        order.setShippingContact(shipping);
        order.setBillingContact(billing);

        orderHeaderRepository.save(order);

        return mapToResponse(order);
    }
    @Override
    public void deleteOrder(Long orderId) {

        OrderHeader order = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        orderHeaderRepository.delete(order);
    }
    @Override
    public OrderResponse addOrderItem(Long orderId, OrderItemRequest request) {

        // Get Order
        OrderHeader order = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Validate Product
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Create Order Item
        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(request.getQuantity());
        item.setStatus(request.getStatus());

        orderItemRepository.save(item);

        // Reload updated order
        order = orderHeaderRepository.findById(orderId).get();

        return mapToResponse(order);
    }
    @Override
    public OrderResponse updateOrderItem(Long orderId, Long orderItemSeqId, UpdateOrderItemRequest request) {

        OrderHeader order = orderHeaderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        OrderItem item = orderItemRepository.findById(orderItemSeqId)
                .orElseThrow(() -> new RuntimeException("Order Item not found"));

        if (request.getQuantity() != null) {
            item.setQuantity(request.getQuantity());
        }

        if (request.getStatus() != null) {
            item.setStatus(request.getStatus());
        }

        orderItemRepository.save(item);

        // reload latest order state
        order = orderHeaderRepository.findById(orderId).get();

        return mapToResponse(order);
    }





    private OrderResponse mapToResponse(OrderHeader order) {

        OrderResponse res = new OrderResponse();

        res.setOrderId(order.getOrderId());
        res.setOrderDate(order.getOrderDate());

        res.setCustomerId(order.getCustomer().getCustomerId());
        res.setCustomerName(order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName());

        res.setShippingContactId(order.getShippingContact().getContactMechId());
        res.setShippingAddress(order.getShippingContact().getStreetAddress() + ", "
                + order.getShippingContact().getCity() + ", "
                + order.getShippingContact().getState());

        res.setBillingContactId(order.getBillingContact().getContactMechId());
        res.setBillingAddress(order.getBillingContact().getStreetAddress() + ", "
                + order.getBillingContact().getCity() + ", "
                + order.getBillingContact().getState());

        res.setItems(order.getItems().stream().map(item -> {
            OrderItemResponse ir = new OrderItemResponse();
            ir.setOrderItemSeqId(item.getOrderItemSeqId());
            ir.setProductId(item.getProduct().getProductId());
            ir.setProductName(item.getProduct().getProductName());
            ir.setQuantity(item.getQuantity());
            ir.setStatus(item.getStatus());
            return ir;
        }).collect(Collectors.toList()));

        return res;
    }
}
