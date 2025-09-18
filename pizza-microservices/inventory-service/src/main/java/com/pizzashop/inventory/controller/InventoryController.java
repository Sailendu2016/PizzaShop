package com.pizzashop.inventory.controller;

import com.pizzashop.inventory.model.InventoryItem;
import com.pizzashop.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class InventoryController {
    
    @Autowired
    private InventoryService inventoryService;
    
    @GetMapping
    public ResponseEntity<List<InventoryItem>> getAllInventoryItems() {
        List<InventoryItem> items = inventoryService.getAllInventoryItems();
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<InventoryItem>> getAvailableItems() {
        List<InventoryItem> items = inventoryService.getAvailableItems();
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<InventoryItem> getInventoryItemById(@PathVariable String id) {
        InventoryItem item = inventoryService.getInventoryItemById(id);
        return ResponseEntity.ok(item);
    }
    
    @GetMapping("/item/{itemName}")
    public ResponseEntity<InventoryItem> getInventoryItemByName(@PathVariable String itemName) {
        InventoryItem item = inventoryService.getInventoryItemByName(itemName);
        return ResponseEntity.ok(item);
    }
    
    @PostMapping
    public ResponseEntity<InventoryItem> createInventoryItem(@Valid @RequestBody InventoryItem item) {
        InventoryItem createdItem = inventoryService.createInventoryItem(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdItem);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<InventoryItem> updateInventoryItem(@PathVariable String id, @Valid @RequestBody InventoryItem item) {
        InventoryItem updatedItem = inventoryService.updateInventoryItem(id, item);
        return ResponseEntity.ok(updatedItem);
    }
    
    @PutMapping("/{id}/quantity")
    public ResponseEntity<InventoryItem> updateQuantity(@PathVariable String id, @RequestParam Integer quantity) {
        InventoryItem updatedItem = inventoryService.updateQuantity(id, quantity);
        return ResponseEntity.ok(updatedItem);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventoryItem(@PathVariable String id) {
        inventoryService.deleteInventoryItem(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/low-stock")
    public ResponseEntity<List<InventoryItem>> getLowStockItems() {
        List<InventoryItem> items = inventoryService.getLowStockItems();
        return ResponseEntity.ok(items);
    }
}





