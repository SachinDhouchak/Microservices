package com.microservice.orders.controller;

import com.microservice.orders.dto.OrderRequestDto;
import com.microservice.orders.dto.OrderResponseDto;
import com.microservice.orders.entity.Order;
import com.microservice.orders.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/getSingleOrder")
    public OrderResponseDto getOrderById(@RequestParam Long orderId, @RequestParam Long productId) {
        return orderService.getOrderById(orderId, productId);
    }

    @PostMapping("")
    public ResponseEntity<?> createOrder(@RequestBody OrderRequestDto orderRequestDto) {
        Order order = orderService.createOrder(orderRequestDto);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    @PutMapping("")
    public ResponseEntity<?> updateOrder(@RequestBody OrderRequestDto orderRequestDto) {
        Order order = orderService.updateOrder(orderRequestDto);
        return new ResponseEntity<>(order, HttpStatus.OK);
    }


}