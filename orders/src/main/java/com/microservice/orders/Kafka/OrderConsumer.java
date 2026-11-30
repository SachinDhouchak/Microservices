package com.microservice.orders.Kafka;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.microservice.common.events.InventoryResponseEvent;
import com.microservice.common.events.PaymentRequestEvent;
import com.microservice.common.events.PaymentResponseEvent;
import com.microservice.orders.entity.Order;
import com.microservice.orders.repository.OrderRepository;

@Component
public class OrderConsumer {

    @Autowired OrderRepository orderRepository;
    @Autowired OrderProducer orderProducer;

    @KafkaListener(topics = "inventory-response-topic", groupId = "order-group")
    public void consume(InventoryResponseEvent event) {

        Optional<Order> orderOpt = orderRepository.findById(event.orderId());

        if(orderOpt.isPresent()) {
            Order order = orderOpt.get();

            if(event.available()) {
                PaymentRequestEvent paymentRequestEvent =
                        new PaymentRequestEvent(event.orderId(), event.amount(), event.paymentMethod());

                orderProducer.sendPaymentEvent(paymentRequestEvent);

            } else {
                order.setOrderStatus("FAILED");
            }

            orderRepository.save(order);
        }


    }


    @KafkaListener(topics = "payment-response-topic", groupId = "payment-group")
    public void paymentConsume(PaymentResponseEvent event) {

        Optional<Order> orderOpt = orderRepository.findById(event.OrderId());

        if(orderOpt.isPresent()) {
            Order order = orderOpt.get();

            if(event.paymentStatus().equals("SUCCESS")) {
                order.setOrderStatus("SUCCESS");
            } else {
                order.setOrderStatus("PAYMENT_FAILED");
            }

            orderRepository.save(order);
        }

    }

}
