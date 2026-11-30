package com.microservice.orders.dto;

public record PaymentRequestEvent(Long orderId, Double amount, String paymentMethod) {

}
