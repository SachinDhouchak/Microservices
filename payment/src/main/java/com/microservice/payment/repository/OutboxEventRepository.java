package com.microservice.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.payment.entity.OutboxEvent;


public interface OutboxEventRepository extends JpaRepository<OutboxEvent, Long> {

    List<OutboxEvent> findByStatus(String string);

}
