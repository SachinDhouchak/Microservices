package com.microservice.common.events;

public record InventoryResponseEvent(Long orderId, Long productId, boolean available, Double amount, String paymentMethod) {

}
