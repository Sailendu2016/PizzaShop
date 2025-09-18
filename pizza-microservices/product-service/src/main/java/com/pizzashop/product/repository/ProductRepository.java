package com.pizzashop.product.repository;

import com.pizzashop.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    List<Product> findByIsAvailableTrue();
    
    List<Product> findByNameContainingIgnoreCase(String name);
}

