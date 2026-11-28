package com.microservice.orders.FeignClient.Payment;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "payment", path ="/api/payments" )
public interface PaymentClient {

    @GetMapping("")
    public List<PaymentClientResponseDto> getAllPayments();

    @GetMapping("/getSinglePayment")
    public PaymentClientResponseDto getPaymentById(@RequestParam Long paymentId);

    @PostMapping
    public PaymentClientResponseDto createPayment(@RequestBody PaymentClientRequestDto paymentRequestDto);

    @PutMapping
    public PaymentClientResponseDto updatePayment(@RequestBody PaymentClientRequestDto paymentRequestDto);

}
