package com.microservice.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryRequestDTO {

    private Long productId;
    private String productName;
    private String description;
    private BigDecimal price;
    private Integer quantityAvailable;


}