package com.microservice.inventory.kakfa;

import jakarta.ws.rs.NotFoundException;
import java.util.Optional;

import org.hibernate.annotations.NotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.microservice.common.events.InventoryResponseEvent;
import com.microservice.common.events.OrderCreatedEvent;
import com.microservice.common.events.PaymentRequestEvent;
import com.microservice.common.events.PaymentResponseEvent;
import com.microservice.inventory.entity.Inventory;
import com.microservice.inventory.repository.InventoryRepository;

@Component
public class InventoryConsumer {

    @Autowired InventoryRepository inventoryRepository;
    @Autowired InventoryProducer inventoryProducer;


    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void consumeCratedOrder(OrderCreatedEvent event) {

        Optional<Inventory> inventoryOpt =  inventoryRepository.findById(event.productId());

        boolean available = false;

        if(inventoryOpt.isPresent()) {
            Inventory inventory = inventoryOpt.get();

            if(inventory.getQuantityAvailable() >= event.quantity()) {
                available = true;
                inventory.setQuantityAvailable(inventory.getQuantityAvailable() - event.quantity());
                inventoryRepository.save(inventory);
            }
        }

        PaymentRequestEvent paymentRequestEvent
                = new PaymentRequestEvent(event.orderId(), event.productId(), event.quantity(), event.amount(), event.paymentMethod() );

        inventoryProducer.sendPaymentEvent(paymentRequestEvent);

    }


    @KafkaListener(topics = "payment-response-topic", groupId = "inventory-group-v3")
    public void consumePaymentFailed(PaymentResponseEvent paymentResponseEvent) {

        if(!"SUCCESS".equals(paymentResponseEvent.paymentStatus())) {
            System.out.println("Restore Store process is going on");
            inventoryRepository.restoreStock(paymentResponseEvent.productId(), paymentResponseEvent.quantity());
        }
    }

}
