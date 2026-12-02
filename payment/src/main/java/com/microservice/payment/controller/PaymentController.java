package com.microservice.payment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.microservice.payment.dto.PaymentRequestDto;
import com.microservice.payment.entity.Payment;
import com.microservice.payment.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("")
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/getSinglePayment")
    public Payment getPaymentById(@RequestParam Long paymentId) {
        return paymentService.getPaymentById(paymentId);
    }

    @PostMapping
    public Payment createPayment(@RequestBody PaymentRequestDto paymentRequestDto) throws JsonProcessingException {
        return paymentService.createPayment(paymentRequestDto);
    }

    @PutMapping
    public Payment updatePayment(@RequestBody PaymentRequestDto paymentRequestDto) {
        return paymentService.updatePayment(paymentRequestDto);
    }

}
