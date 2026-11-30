package com.microservice.payment.dto;

public record PaymentRequestEvent(Long orderId, Double amount, String paymentMethod) {

}
