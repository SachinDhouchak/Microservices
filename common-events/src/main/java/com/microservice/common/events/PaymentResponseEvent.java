package com.microservice.common.events;

import java.time.LocalDateTime;

public record PaymentResponseEvent(Long paymentId, Long OrderId, Double amount, String paymentMethod, String paymentStatus, String transactionId, LocalDateTime paymentDate) {

}
