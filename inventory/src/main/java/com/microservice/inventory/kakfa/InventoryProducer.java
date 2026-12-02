package com.microservice.inventory.kakfa;

import lombok.RequiredArgsConstructor;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.microservice.common.events.InventoryResponseEvent;
import com.microservice.common.events.PaymentRequestEvent;

@Service
@RequiredArgsConstructor
public class InventoryProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendPaymentEvent(PaymentRequestEvent event) {
        kafkaTemplate.send("payment-topic", event);
    }


}
