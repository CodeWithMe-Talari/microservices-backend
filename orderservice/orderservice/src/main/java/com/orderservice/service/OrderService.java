package com.orderservice.service;

import com.orderservice.client.ProductClient;
import com.orderservice.event.OrderCreatedEvent;
import com.orderservice.event.OrderEventProducer;
import com.orderservice.model.Order;
import com.orderservice.record.OrderRequest;
import com.orderservice.record.OrderResponse;
import com.orderservice.record.ProductResponse;
import com.orderservice.repo.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepository;
    @Autowired
    OrderEventProducer orderEventProducer;

    @Autowired
    ProductClient productClient;

    public OrderResponse save(OrderRequest request) {

        ProductResponse product =
                productClient.getProduct(request.productId());

        if (request.quantity() == null || request.quantity() <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        if (product.stock() < request.quantity()) {
            throw new IllegalArgumentException(
                    "Insufficient stock");
        }

        BigDecimal totalPrice = product.price()
                .multiply(BigDecimal.valueOf(request.quantity()));

        Order order = new Order();
        order.setProductId(product.id());
        order.setQuantity(request.quantity());
        order.setTotalPrice(totalPrice);
        order.setStatus("CREATED");

        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getOrderId(),
                savedOrder.getProductId(),
                savedOrder.getQuantity(),
                savedOrder.getTotalPrice(),
                savedOrder.getCreatedAt());

        orderEventProducer.publishOrderCreated(event);

        return toResponse(savedOrder);
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getOrderId(),
                order.getProductId(),
                order.getStatus(),
                order.getQuantity(),
                order.getTotalPrice()
        );
    }

    public List<OrderResponse> getAll() {
        return orderRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }
    // READ ONE
    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + id));

        return toResponse(order);
    }

    // UPDATE
    public OrderResponse update(
            Long id, OrderRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + id));

        order.setTotalPrice(request.totalPrice());
        order.setStatus(request.status());

        return toResponse(orderRepository.save(order));
    }

    // DELETE
    public void delete(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Product not found: " + id);
        }

        orderRepository.deleteById(id);
    }

}
