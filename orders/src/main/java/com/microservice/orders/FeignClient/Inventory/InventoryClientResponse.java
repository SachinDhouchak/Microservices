package com.microservice.orders.FeignClient.Inventory;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryClientResponse {

        private Long productId;

        private String productName;

        private String description;

        private BigDecimal price;

        private Integer quantityAvailable;

        private LocalDateTime createdDate;

}
