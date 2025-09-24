package com.fooddelivery.delivery.controller;

import com.fooddelivery.delivery.model.Delivery;
import com.fooddelivery.delivery.model.Driver;
import com.fooddelivery.delivery.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/deliveries")
@CrossOrigin(origins = "*")
public class DeliveryController {
    
    @Autowired
    private DeliveryService deliveryService;
    
    @PostMapping("/assign")
    public ResponseEntity<Delivery> assignDelivery(@RequestBody Map<String, Object> request) {
        Long orderId = ((Number) request.get("orderId")).longValue();
        String deliveryAddress = (String) request.get("deliveryAddress");
        String correlationId = (String) request.get("correlationId");
        
        try {
            Delivery delivery = deliveryService.assignDelivery(orderId, deliveryAddress, correlationId);
            return ResponseEntity.ok(delivery);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Delivery> updateDeliveryStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        try {
            Delivery.DeliveryStatus status = Delivery.DeliveryStatus.valueOf(request.get("status").toUpperCase());
            Delivery delivery = deliveryService.updateDeliveryStatus(id, status);
            return ResponseEntity.ok(delivery);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/cancel")
    public ResponseEntity<Void> cancelDelivery(@RequestBody Map<String, Object> request) {
        Long orderId = ((Number) request.get("orderId")).longValue();
        String correlationId = (String) request.get("correlationId");
        
        deliveryService.cancelDelivery(orderId, correlationId);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping
    public ResponseEntity<List<Delivery>> getAllDeliveries() {
        return ResponseEntity.ok(deliveryService.getAllDeliveries());
    }
    
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<Delivery>> getDeliveriesByDriver(@PathVariable Long driverId) {
        return ResponseEntity.ok(deliveryService.getDeliveriesByDriver(driverId));
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Delivery>> getDeliveriesByStatus(@PathVariable String status) {
        try {
            Delivery.DeliveryStatus deliveryStatus = Delivery.DeliveryStatus.valueOf(status.toUpperCase());
            return ResponseEntity.ok(deliveryService.getDeliveriesByStatus(deliveryStatus));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<Delivery> getDeliveryByOrderId(@PathVariable Long orderId) {
        return deliveryService.getDeliveryByOrderId(orderId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    // Driver endpoints
    @PostMapping("/drivers")
    public ResponseEntity<Driver> createDriver(@RequestBody Map<String, String> request) {
        Driver driver = deliveryService.createDriver(
            request.get("name"),
            request.get("email"),
            request.get("phone"),
            request.get("vehicleType"),
            request.get("licensePlate")
        );
        return ResponseEntity.ok(driver);
    }
    
    @GetMapping("/drivers")
    public ResponseEntity<List<Driver>> getAllDrivers() {
        return ResponseEntity.ok(deliveryService.getAllDrivers());
    }
    
    @GetMapping("/drivers/status/{status}")
    public ResponseEntity<List<Driver>> getDriversByStatus(@PathVariable String status) {
        try {
            Driver.DriverStatus driverStatus = Driver.DriverStatus.valueOf(status.toUpperCase());
            return ResponseEntity.ok(deliveryService.getDriversByStatus(driverStatus));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
