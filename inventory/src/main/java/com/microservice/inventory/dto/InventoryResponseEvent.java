package com.microservice.inventory.dto;

public record InventoryResponseEvent(Long orderId, Long productId, boolean available, Double amount, String paymentMethod) {

}
