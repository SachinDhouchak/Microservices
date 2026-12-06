package com.microservice.payment.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.microservice.common.events.PaymentRequestEvent;
import com.microservice.common.events.PaymentResponseEvent;
import com.microservice.payment.dto.PaymentRequestDto;
import com.microservice.payment.entity.OutboxEvent;
import com.microservice.payment.entity.Payment;
import com.microservice.payment.repository.OutboxEventRepository;
import com.microservice.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class PaymentService {

    @Autowired private PaymentRepository paymentRepository;

    @Autowired private ObjectMapper objectMapper;

    @Autowired private OutboxEventRepository outboxEventRepository;

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long paymentId) {
        Optional<Payment> payment = paymentRepository.findById(paymentId);

        if(payment.isPresent()) {
            return payment.get();
        } else {
            throw new RuntimeException("Payment with id " + paymentId + " is not ");
        }
    }

    // create payment
    public Payment createPayment(PaymentRequestDto dto) throws JsonProcessingException {

        Payment payment = new Payment();
        payment.setOrderId(dto.getOrderId());
        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setTransactionId(dto.getTransactionId());
        payment.setPaymentDate(LocalDateTime.now());
        Payment savedPayment = paymentRepository.save(payment);

        return savedPayment;
    }

    @Transactional
    public Payment processPayment(PaymentRequestEvent event)  throws JsonProcessingException {

        Payment payment = new Payment();
        payment.setOrderId(event.orderId());
        payment.setAmount(event.amount());
        payment.setPaymentMethod(event.paymentMethod());
        payment.setPaymentStatus("SUCCESS");
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaymentDate(LocalDateTime.now());
        Payment savedPayment = paymentRepository.save(payment);

        PaymentResponseEvent paymentResponseEvent =
                new PaymentResponseEvent(savedPayment.getPaymentId(), event.quantity() ,savedPayment.getOrderId(),
                                         event.productId(),
                                         savedPayment.getAmount(), savedPayment.getPaymentMethod(),
                                         savedPayment.getPaymentStatus(), savedPayment.getTransactionId(), savedPayment.getPaymentDate());


        OutboxEvent outboxEvent = new OutboxEvent();
        outboxEvent.setAggregateId(savedPayment.getOrderId().toString());
        outboxEvent.setEventType("PAYMENT_EVENT");
        outboxEvent.setPayload(objectMapper.writeValueAsString(paymentResponseEvent));
        outboxEvent.setStatus("SUCCESS");
        outboxEvent.setCreatedAt(LocalDateTime.now());
        outboxEventRepository.save(outboxEvent);

        return savedPayment;

    }

    // update payment
    public Payment updatePayment(PaymentRequestDto dto) {

        Payment payment = paymentRepository.findById(dto.getPaymentId())
                                           .orElseThrow(() ->
                                                                new RuntimeException("Payment with id "
                                                                                             + dto.getPaymentId() + " is not found"));

        payment.setOrderId(dto.getOrderId());
        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setTransactionId(dto.getTransactionId());
        payment.setPaymentDate(LocalDateTime.now());

        return paymentRepository.save(payment);
    }
}