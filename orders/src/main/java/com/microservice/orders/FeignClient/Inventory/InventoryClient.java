package com.microservice.orders.FeignClient.Inventory;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "inventory", path = "/api/inventory")
public interface InventoryClient {

    @GetMapping("")
    public List<InventoryClientResponse> getAllProducts();

    @GetMapping("/getInventoryById")
    public InventoryClientResponse getProductById(@RequestParam Long productId);

    @PostMapping("")
    public InventoryClientResponse createProduct(@RequestBody InventoryClientRequestDTO inventoryRequestDTO);

    @PutMapping("")
    public InventoryClientResponse updateProduct(@RequestBody InventoryClientRequestDTO inventoryRequestDTO);

    @PostMapping("/reservedProduct")
    public Integer reservedStock(@RequestParam Long productId, @RequestParam Integer quantity);

    @PostMapping("/restoreProduct")
    public Integer restoreStock(@RequestParam Long productId, @RequestParam Integer quantity);
}
