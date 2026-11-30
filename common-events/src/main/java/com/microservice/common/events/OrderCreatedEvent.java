package com.microservice.common.events;

public record OrderCreatedEvent(Long orderId, Long productId, Integer quantity, Double amount, String paymentMethod) {

}
