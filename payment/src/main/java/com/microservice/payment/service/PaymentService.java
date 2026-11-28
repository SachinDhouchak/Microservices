package com.microservice.payment.service;

import com.microservice.payment.dto.PaymentRequestDto;
import com.microservice.payment.entity.Payment;
import com.microservice.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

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
    public Payment createPayment(PaymentRequestDto dto) {

        Payment payment = new Payment();

        payment.setOrderId(dto.getOrderId());
        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setTransactionId(dto.getTransactionId());
        payment.setPaymentDate(LocalDateTime.now());

        return paymentRepository.save(payment);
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