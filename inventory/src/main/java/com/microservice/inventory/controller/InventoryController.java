package com.microservice.inventory.controller;

import com.microservice.inventory.dto.InventoryRequestDTO;
import com.microservice.inventory.entity.Inventory;
import com.microservice.inventory.service.InventoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    public List<Inventory> getAllProducts() {
        return inventoryService.getAllProducts();
    }

    @GetMapping("/getInventoryById")
    public Inventory getProductById(@RequestParam Long productId) {
        return inventoryService.getProductById(productId);
    }

    @PostMapping
    public Inventory createProduct(@RequestBody InventoryRequestDTO inventoryRequestDTO) {
        return inventoryService.createProduct(inventoryRequestDTO);
    }

    @PutMapping
    public Inventory updateProduct(@RequestBody InventoryRequestDTO inventoryRequestDTO) {
        return inventoryService.updateProduct(inventoryRequestDTO);
    }

    @PostMapping("/reservedProduct")
    public Integer reservedStock(@RequestParam Long productId, @RequestParam Integer quantity) {
        return inventoryService.reservedStock(productId, quantity);
    }

    @PostMapping("/restoreProduct")
    public Integer restoreStock(@RequestParam Long productId, @RequestParam Integer quantity) {
        return inventoryService.restoreStock(productId, quantity);
    }

}