package com.microservice.inventory.dto;

public record PaymentRequestEvent(Long orderId, Double amount, String paymentMethod) {

}
