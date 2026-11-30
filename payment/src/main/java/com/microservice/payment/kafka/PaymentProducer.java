package com.microservice.payment.kafka;

import lombok.RequiredArgsConstructor;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.microservice.common.events.PaymentResponseEvent;

@Service
@RequiredArgsConstructor
public class PaymentProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendPaymentResponse(PaymentResponseEvent event) {
        kafkaTemplate.send("payment-response-topic", event);
    }

}
