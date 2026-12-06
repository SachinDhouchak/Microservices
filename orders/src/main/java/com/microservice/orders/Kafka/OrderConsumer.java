package com.microservice.orders.Kafka;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.microservice.common.events.PaymentResponseEvent;
import com.microservice.orders.entity.Order;
import com.microservice.orders.repository.OrderRepository;

@Component
public class OrderConsumer {

    @Autowired
    OrderRepository orderRepository;

    @KafkaListener(topics = "payment-response-topic", groupId = "order-group")
    public void paymentConsume(PaymentResponseEvent event) {

        Optional<Order> orderOpt = null;

        if ("SUCCESS".equals(event.paymentStatus())) {
            orderOpt = orderRepository.findById(event.OrderId());

            if (orderOpt.isPresent()) {
                Order order = orderOpt.get();
                order.setOrderStatus("SUCCESS");
                orderRepository.save(order);
            }
        } else {
            orderOpt = orderRepository.findById(event.OrderId());
            if (orderOpt.isPresent()) {
                Order order = orderOpt.get();
                order.setOrderStatus("FAILED");
                orderRepository.save(order);
            }
        }
    }

}

