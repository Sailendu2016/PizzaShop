package com.pizzashop.inventory.repository;

import com.pizzashop.inventory.model.InventoryItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryRepository extends MongoRepository<InventoryItem, String> {
    
    Optional<InventoryItem> findByItem(String item);
    
    List<InventoryItem> findByIsAvailableTrue();
    
    List<InventoryItem> findByQuantityLessThan(Integer quantity);
}





