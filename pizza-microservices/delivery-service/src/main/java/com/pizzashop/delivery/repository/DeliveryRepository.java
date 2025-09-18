package com.pizzashop.delivery.repository;

import com.pizzashop.delivery.model.Delivery;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryRepository extends MongoRepository<Delivery, String> {
    
    Optional<Delivery> findByOrderId(Long orderId);
    
    List<Delivery> findByStatus(Delivery.DeliveryStatus status);
    
    List<Delivery> findByDeliveryPerson(String deliveryPerson);
}





