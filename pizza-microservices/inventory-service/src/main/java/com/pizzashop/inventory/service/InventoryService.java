package com.pizzashop.inventory.service;

import com.pizzashop.inventory.model.InventoryItem;
import com.pizzashop.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {
    
    @Autowired
    private InventoryRepository inventoryRepository;
    
    public List<InventoryItem> getAllInventoryItems() {
        return inventoryRepository.findAll();
    }
    
    public List<InventoryItem> getAvailableItems() {
        return inventoryRepository.findByIsAvailableTrue();
    }
    
    public InventoryItem getInventoryItemById(String id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory item not found with id: " + id));
    }
    
    public InventoryItem getInventoryItemByName(String itemName) {
        return inventoryRepository.findByItem(itemName)
                .orElseThrow(() -> new RuntimeException("Inventory item not found with name: " + itemName));
    }
    
    public InventoryItem createInventoryItem(InventoryItem item) {
        return inventoryRepository.save(item);
    }
    
    public InventoryItem updateInventoryItem(String id, InventoryItem itemDetails) {
        InventoryItem item = getInventoryItemById(id);
        item.setItem(itemDetails.getItem());
        item.setQuantity(itemDetails.getQuantity());
        item.setUnit(itemDetails.getUnit());
        item.setMinStockLevel(itemDetails.getMinStockLevel());
        item.setIsAvailable(itemDetails.getIsAvailable());
        return inventoryRepository.save(item);
    }
    
    public InventoryItem updateQuantity(String id, Integer quantity) {
        InventoryItem item = getInventoryItemById(id);
        item.setQuantity(quantity);
        return inventoryRepository.save(item);
    }
    
    public void deleteInventoryItem(String id) {
        InventoryItem item = getInventoryItemById(id);
        inventoryRepository.delete(item);
    }
    
    public List<InventoryItem> getLowStockItems() {
        return inventoryRepository.findByQuantityLessThan(10); // Assuming 10 is low stock threshold
    }
}





