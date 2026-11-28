package com.microservice.inventory.service;


import com.microservice.inventory.dto.InventoryRequestDTO;
import com.microservice.inventory.entity.Inventory;
import com.microservice.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Inventory> getAllProducts() {
        return inventoryRepository.findAll();
    }

    public Inventory getProductById(Long productId) {
        Optional<Inventory> inventory = inventoryRepository.findById(productId);

        if(inventory.isPresent()) {
            return inventory.get();
        }else {
            throw new RuntimeException("inventory with id " + productId + " is not found");
        }
    }


    public Inventory createProduct(InventoryRequestDTO dto) {

        Inventory inventory = new Inventory();

        inventory.setProductName(dto.getProductName());
        inventory.setDescription(dto.getDescription());
        inventory.setPrice(dto.getPrice());
        inventory.setQuantityAvailable(dto.getQuantityAvailable());
        inventory.setCreatedDate(LocalDateTime.now());

        return inventoryRepository.save(inventory);
    }

    public Inventory updateProduct(InventoryRequestDTO dto) {

        Inventory inventory = inventoryRepository.findById(dto.getProductId())
                                                 .orElseThrow(() ->
                                                                      new RuntimeException("Inventory with id "
                                                                                                   + dto.getProductId()
                                                                                                   + " is not found"));

        inventory.setProductName(dto.getProductName());
        inventory.setDescription(dto.getDescription());
        inventory.setPrice(dto.getPrice());
        inventory.setQuantityAvailable(dto.getQuantityAvailable());

        return inventoryRepository.save(inventory);
    }


    // reserved stock
    public Integer reservedStock(Long productId, Integer quantity) {
        return inventoryRepository.reservedStock(productId, quantity);
    }

    // restoreStock stock
    public Integer restoreStock(Long productId, Integer quantity) {
        return inventoryRepository.restoreStock(productId, quantity);
    }


}