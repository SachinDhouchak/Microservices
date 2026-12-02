package com.microservice.payment.scheduler;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.microservice.payment.entity.OutboxEvent;
import com.microservice.payment.repository.OutboxEventRepository;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    @Autowired private final OutboxEventRepository outboxEventRepository;
    @Autowired private final KafkaTemplate<String, Object> kafkaTemplate;

    @Scheduled(fixedDelay = 5000)
    public void publishedPendingEvents() {

        List<OutboxEvent> events = outboxEventRepository.findByStatus("PENDING");

        for (OutboxEvent event : events) {
            try {
                kafkaTemplate.send("payment-response-topic", event.getPayload());
                event.setStatus("PUBLISHED");
                outboxEventRepository.save(event);
            } catch (RuntimeException e) {
                System.out.println("Something went wrong while saving in outbox table");
                throw new RuntimeException(e);
            }

        }
    }

}
