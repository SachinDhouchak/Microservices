package com.microservice.payment.scheduler;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microservice.common.events.PaymentResponseEvent;
import com.microservice.payment.entity.OutboxEvent;
import com.microservice.payment.repository.OutboxEventRepository;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    @Autowired private final OutboxEventRepository outboxEventRepository;
    @Autowired private final KafkaTemplate<String, Object> kafkaTemplate;
    @Autowired private final ObjectMapper objectMapper;

    @Scheduled(fixedDelay = 5000)
    public void publishedPendingEvents() {

        List<OutboxEvent> events = outboxEventRepository.findByStatus("PENDING");

        System.out.println("Found events: " + events.size());

        for (OutboxEvent event : events) {
            try {
                PaymentResponseEvent paymentResponseEvent =
                        objectMapper.readValue(event.getPayload(), PaymentResponseEvent.class);

                kafkaTemplate.send("payment-response-topic", paymentResponseEvent).get();
                event.setStatus("PUBLISHED");
                outboxEventRepository.save(event);

            } catch (RuntimeException e) {
                System.out.println("Something went wrong while saving in outbox table");
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (JsonMappingException e) {
                throw new RuntimeException(e);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }

        }
    }

}
