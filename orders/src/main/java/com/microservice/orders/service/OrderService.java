package com.microservice.orders.service;

import com.microservice.orders.FeignClient.Inventory.InventoryClient;
import com.microservice.orders.FeignClient.Inventory.InventoryClientResponse;
import com.microservice.orders.FeignClient.Payment.PaymentClient;
import com.microservice.orders.FeignClient.Payment.PaymentClientRequestDto;
import com.microservice.orders.FeignClient.Payment.PaymentClientResponseDto;
import com.microservice.orders.dto.OrderMapper;
import com.microservice.orders.dto.OrderRequestDto;
import com.microservice.orders.dto.OrderResponseDto;
import com.microservice.orders.entity.Order;
import com.microservice.orders.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private InventoryClient inventoryClient;

    @Autowired
    private PaymentClient paymentClient;



    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public OrderResponseDto getOrderById(Long orderId, Long productId) {

        InventoryClientResponse inventoryClientResponse = inventoryClient.getProductById(productId);

        Optional<Order> order = orderRepository.findById(orderId);

        if(order.isPresent()) {
            OrderResponseDto orderResponseDto = OrderMapper.toOrderResponseDto(order.get(), inventoryClientResponse);
            return orderResponseDto;
        } else {
            throw new RuntimeException("Order not found with id: " + orderId);
        }
    }


    // create order
    public Order createOrder(OrderRequestDto orderRequestDto) {

        // call to inventory service to reserved the quantity of product
       Integer isInventorySucceed =  inventoryClient.reservedStock(orderRequestDto.getProductId(), orderRequestDto.getQuantity());

       if(isInventorySucceed == 0) {
           throw new RuntimeException("Product is not reserved");
       }

       // call Payment
       PaymentClientRequestDto paymentClientRequestDto = new PaymentClientRequestDto();
         paymentClientRequestDto.setOrderId(17L);
         paymentClientRequestDto.setAmount(orderRequestDto.getTotalAmount());
         paymentClientRequestDto.setPaymentMethod("UPI");
         paymentClientRequestDto.setPaymentStatus("SUCCESS");
         paymentClientRequestDto.setTransactionId("TXN1002");
         paymentClientRequestDto.setPaymentDate(LocalDateTime.now());

        System.out.println("Calling Payment service");


        try {
            PaymentClientResponseDto paymentClientResponseDto =  paymentClient.createPayment(paymentClientRequestDto);
        } catch (RuntimeException e) {
            inventoryClient.restoreStock(orderRequestDto.getProductId(), orderRequestDto.getQuantity());
            throw new RuntimeException("Something went wrong while creating order");
        }

       Order order = new Order();
       order.setCustomerName(orderRequestDto.getCustomerName());
       order.setProductId(orderRequestDto.getProductId());
       order.setQuantity(orderRequestDto.getQuantity());
       order.setTotalAmount(orderRequestDto.getTotalAmount());
       order.setOrderStatus("SUCCESS");
       order.setOrderDate(LocalDateTime.now());

       try {
           return orderRepository.save(order);
       } catch (RuntimeException e) {
           inventoryClient.restoreStock(orderRequestDto.getProductId(), orderRequestDto.getQuantity());
           throw new RuntimeException("Something went wrong while creating order");
       }
    }


    // update order
    public Order updateOrder(OrderRequestDto orderRequestDto) {

        Order order = orderRepository.findById(orderRequestDto.getOrderId()).orElseThrow(
                ()-> new RuntimeException("Order Id " + orderRequestDto.getOrderId() + " is not found")
        );

        order.setCustomerName(orderRequestDto.getCustomerName());
        order.setProductId(orderRequestDto.getProductId());
        order.setQuantity(orderRequestDto.getQuantity());
        order.setTotalAmount(orderRequestDto.getTotalAmount());
        order.setOrderDate(LocalDateTime.now());

        return orderRepository.save(order);

    }
}