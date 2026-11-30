package com.microservice.inventory.kakfa;

import lombok.RequiredArgsConstructor;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.microservice.inventory.dto.InventoryResponseEvent;

@Service
@RequiredArgsConstructor
public class InventoryProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendInventoryResponse(InventoryResponseEvent response) {
        kafkaTemplate.send("inventory-response-topic", response);
    }


}
