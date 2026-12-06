package com.microservice.common.events;

import java.time.LocalDateTime;

public record PaymentResponseEvent(Long paymentId, Integer quantity, Long OrderId, Long productId, Double amount, String paymentMethod, String paymentStatus, String transactionId, LocalDateTime paymentDate) {

}
