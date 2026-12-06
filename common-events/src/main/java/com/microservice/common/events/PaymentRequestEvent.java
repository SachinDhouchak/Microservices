package com.microservice.common.events;

public record PaymentRequestEvent(Long orderId, Long productId, Integer quantity,  Double amount, String paymentMethod) {

}
