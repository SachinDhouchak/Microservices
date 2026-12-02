package com.microservice.payment.kafka;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.microservice.common.events.PaymentRequestEvent;
import com.microservice.common.events.PaymentResponseEvent;
import com.microservice.payment.entity.Payment;
import com.microservice.payment.repository.PaymentRepository;
import com.microservice.payment.service.PaymentService;

@Component
public class PaymentConsumer {

    @Autowired private PaymentRepository paymentRepository;
    @Autowired private PaymentService paymentService;

    @KafkaListener(topics = "payment-topic", groupId = "payment-group")
    public void consume(PaymentRequestEvent event) throws JsonProcessingException {

        paymentService.processPayment(event);

    }



}
