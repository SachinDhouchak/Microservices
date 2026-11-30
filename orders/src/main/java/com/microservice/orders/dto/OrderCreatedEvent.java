package com.microservice.orders.dto;

public record OrderCreatedEvent(Long orderId, Long productId, Integer quantity, Double amount, String paymentMethod) {

}
