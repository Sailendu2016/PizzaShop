package com.pizzashop.delivery.service;

import com.pizzashop.delivery.model.Delivery;
import com.pizzashop.delivery.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DeliveryService {
    
    @Autowired
    private DeliveryRepository deliveryRepository;
    
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }
    
    public Delivery getDeliveryById(String id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found with id: " + id));
    }
    
    public Delivery getDeliveryByOrderId(Long orderId) {
        return deliveryRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Delivery not found for order id: " + orderId));
    }
    
    public List<Delivery> getDeliveriesByStatus(Delivery.DeliveryStatus status) {
        return deliveryRepository.findByStatus(status);
    }
    
    public List<Delivery> getDeliveriesByDeliveryPerson(String deliveryPerson) {
        return deliveryRepository.findByDeliveryPerson(deliveryPerson);
    }
    
    public Delivery createDelivery(Delivery delivery) {
        return deliveryRepository.save(delivery);
    }
    
    public Delivery updateDelivery(String id, Delivery deliveryDetails) {
        Delivery delivery = getDeliveryById(id);
        delivery.setOrderId(deliveryDetails.getOrderId());
        delivery.setDeliveryPerson(deliveryDetails.getDeliveryPerson());
        delivery.setStatus(deliveryDetails.getStatus());
        delivery.setLocation(deliveryDetails.getLocation());
        delivery.setNotes(deliveryDetails.getNotes());
        return deliveryRepository.save(delivery);
    }
    
    public Delivery updateDeliveryStatus(String id, Delivery.DeliveryStatus status) {
        Delivery delivery = getDeliveryById(id);
        delivery.setStatus(status);
        
        // Update timestamps based on status
        switch (status) {
            case PICKED_UP:
                delivery.setPickedUpAt(LocalDateTime.now());
                break;
            case DELIVERED:
                delivery.setDeliveredAt(LocalDateTime.now());
                break;
        }
        
        return deliveryRepository.save(delivery);
    }
    
    public Delivery updateLocation(String id, String location) {
        Delivery delivery = getDeliveryById(id);
        delivery.setLocation(location);
        return deliveryRepository.save(delivery);
    }
    
    public void deleteDelivery(String id) {
        Delivery delivery = getDeliveryById(id);
        deliveryRepository.delete(delivery);
    }
}





