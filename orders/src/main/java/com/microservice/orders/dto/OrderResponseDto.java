package com.microservice.orders.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

import com.microservice.orders.FeignClient.Inventory.InventoryClientResponse;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {

    private Long orderId;

    private String customerName;

    private Long productId;

    private Integer quantity;

    private Double totalAmount;

    private String orderStatus;

    private LocalDateTime orderDate;

    private InventoryClientResponse inventoryClientResponse;


}