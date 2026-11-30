package com.microservice.payment.kafka;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.microservice.common.events.PaymentRequestEvent;
import com.microservice.common.events.PaymentResponseEvent;
import com.microservice.payment.entity.Payment;
import com.microservice.payment.repository.PaymentRepository;

@Component
public class PaymentConsumer {

    @Autowired private PaymentRepository paymentRepository;
    @Autowired private PaymentProducer paymentProducer;

    @KafkaListener(topics = "payment-topic", groupId = "payment-group")
    public void consume(PaymentRequestEvent event) {

        Payment payment = new Payment();
        payment.setOrderId(event.orderId());
        payment.setAmount(event.amount());
        payment.setPaymentMethod(event.paymentMethod());
        payment.setPaymentStatus("SUCCESS");
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaymentDate(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        PaymentResponseEvent paymentResponseEvent =
                new PaymentResponseEvent(savedPayment.getPaymentId(), savedPayment.getOrderId(), savedPayment.getAmount(),
                                         savedPayment.getPaymentMethod(), savedPayment.getPaymentStatus(), savedPayment.getTransactionId(), savedPayment.getPaymentDate() );

        paymentProducer.sendPaymentResponse(paymentResponseEvent);

    }



}
