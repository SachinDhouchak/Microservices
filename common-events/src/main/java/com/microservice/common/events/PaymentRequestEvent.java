package com.microservice.common.events;

public record PaymentRequestEvent(Long orderId, Double amount, String paymentMethod) {

}
