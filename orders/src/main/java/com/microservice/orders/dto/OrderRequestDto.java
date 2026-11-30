package com.microservice.orders.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDto {

    private Long orderId;

    private String customerName;

    private Long productId;

    private Integer quantity;

    private Double totalAmount;

    private String orderStatus;

    private LocalDateTime orderDate;

    private String paymentMethod;

}
