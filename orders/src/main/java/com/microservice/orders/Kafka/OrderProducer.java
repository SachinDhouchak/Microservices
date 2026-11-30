package com.microservice.orders.Kafka;

import lombok.RequiredArgsConstructor;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.microservice.common.events.OrderCreatedEvent;
import com.microservice.common.events.PaymentRequestEvent;

/*  This class is responsible for sending messages from Order Service to Kafka. */
@Service
@RequiredArgsConstructor
public class OrderProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendOrderEvent(OrderCreatedEvent event) {
        kafkaTemplate.send("order-topic", event);
    }

    public void sendPaymentEvent(PaymentRequestEvent event) {
        kafkaTemplate.send("payment-topic", event);
    }

}
