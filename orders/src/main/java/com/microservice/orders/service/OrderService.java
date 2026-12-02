package com.microservice.orders.service;

import com.microservice.orders.FeignClient.Inventory.InventoryClient;
import com.microservice.orders.FeignClient.Inventory.InventoryClientResponse;
import com.microservice.orders.FeignClient.Payment.PaymentClient;
import com.microservice.orders.FeignClient.Payment.PaymentClientRequestDto;
import com.microservice.orders.FeignClient.Payment.PaymentClientResponseDto;
import com.microservice.orders.Kafka.OrderProducer;
import com.microservice.common.events.OrderCreatedEvent;
import com.microservice.orders.dto.OrderMapper;
import com.microservice.orders.dto.OrderRequestDto;
import com.microservice.orders.dto.OrderResponseDto;
import com.microservice.orders.entity.Order;
import com.microservice.orders.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private InventoryClient inventoryClient;
    @Autowired private PaymentClient paymentClient;
    @Autowired private OrderProducer orderProducer;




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

       Order order = new Order();
       order.setCustomerName(orderRequestDto.getCustomerName());
       order.setProductId(orderRequestDto.getProductId());
       order.setQuantity(orderRequestDto.getQuantity());
       order.setTotalAmount(orderRequestDto.getTotalAmount());
       order.setOrderStatus("PENDING");
       order.setOrderDate(LocalDateTime.now());

       try {
           Order savedOrder = orderRepository.save(order);

           // after creating order immediately call event for inventory service
           OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(savedOrder.getOrderId(), savedOrder.getProductId(), savedOrder.getQuantity(),
                                                                       savedOrder.getTotalAmount(), orderRequestDto.getPaymentMethod()
                                                                      );
           orderProducer.sendOrderEvent(orderCreatedEvent);

           return savedOrder;

       } catch (RuntimeException e) {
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