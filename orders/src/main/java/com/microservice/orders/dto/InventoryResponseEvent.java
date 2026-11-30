package com.microservice.orders.dto;

public record InventoryResponseEvent(Long orderId, Long productId, boolean available, Double amount, String paymentMethod) {

}
