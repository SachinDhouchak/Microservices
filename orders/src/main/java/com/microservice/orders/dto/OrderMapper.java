package com.microservice.orders.dto;

import com.microservice.orders.FeignClient.Inventory.InventoryClientResponse;
import com.microservice.orders.entity.Order;

public class OrderMapper {

    public static OrderResponseDto toOrderResponseDto(
            Order order,
            InventoryClientResponse inventoryResponse) {

        OrderResponseDto responseDto = new OrderResponseDto();

        responseDto.setOrderId(order.getOrderId());
        responseDto.setCustomerName(order.getCustomerName());
        responseDto.setProductId(order.getProductId());
        responseDto.setQuantity(order.getQuantity());
        responseDto.setTotalAmount(order.getTotalAmount());
        responseDto.setOrderStatus(order.getOrderStatus());
        responseDto.setOrderDate(order.getOrderDate());

        responseDto.setInventoryClientResponse(inventoryResponse);

        return responseDto;
    }
}
