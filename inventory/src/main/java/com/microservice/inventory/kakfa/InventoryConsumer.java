package com.microservice.inventory.kakfa;

import jakarta.ws.rs.NotFoundException;
import java.util.Optional;

import org.hibernate.annotations.NotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.microservice.inventory.dto.InventoryResponseEvent;
import com.microservice.inventory.dto.OrderCreatedEvent;
import com.microservice.inventory.entity.Inventory;
import com.microservice.inventory.repository.InventoryRepository;

@Component
public class InventoryConsumer {

    @Autowired InventoryRepository inventoryRepository;
    @Autowired InventoryProducer inventoryProducer;


    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void consume(OrderCreatedEvent event) {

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

        InventoryResponseEvent inventoryResponseEvent
                = new InventoryResponseEvent(event.orderId(), event.productId(), available, event.amount(),
                                             event.paymentMethod());

        inventoryProducer.sendInventoryResponse(inventoryResponseEvent);

    }

}
