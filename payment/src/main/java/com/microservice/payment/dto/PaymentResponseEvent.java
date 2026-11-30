package com.microservice.payment.dto;

import java.time.LocalDateTime;

public record PaymentResponseEvent(Long paymentId, Long OrderId, Double amount, String paymentMethod, String paymentStatus, String transactionId, LocalDateTime paymentDate) {

}
