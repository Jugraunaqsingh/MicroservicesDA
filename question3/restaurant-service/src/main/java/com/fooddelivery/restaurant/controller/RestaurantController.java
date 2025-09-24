package com.fooddelivery.restaurant.controller;

import com.fooddelivery.restaurant.model.MenuItem;
import com.fooddelivery.restaurant.model.Restaurant;
import com.fooddelivery.restaurant.model.RestaurantEvent;
import com.fooddelivery.restaurant.service.EventStoreService;
import com.fooddelivery.restaurant.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin(origins = "*")
public class RestaurantController {
    
    @Autowired
    private RestaurantService restaurantService;
    
    @Autowired
    private EventStoreService eventStoreService;
    
    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody Map<String, String> request) {
        String correlationId = request.getOrDefault("correlationId", UUID.randomUUID().toString());
        
        Restaurant restaurant = restaurantService.createRestaurant(
            request.get("name"),
            request.get("address"),
            request.get("phone"),
            request.get("email"),
            correlationId
        );
        
        return ResponseEntity.ok(restaurant);
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Restaurant> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        String correlationId = request.getOrDefault("correlationId", UUID.randomUUID().toString());
        Restaurant.RestaurantStatus status = Restaurant.RestaurantStatus.valueOf(request.get("status"));
        
        Restaurant restaurant = restaurantService.updateRestaurantStatus(id, status, correlationId);
        return ResponseEntity.ok(restaurant);
    }
    
    @PostMapping("/{id}/menu-items")
    public ResponseEntity<MenuItem> addMenuItem(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        String correlationId = (String) request.getOrDefault("correlationId", UUID.randomUUID().toString());
        
        MenuItem menuItem = restaurantService.addMenuItem(
            id,
            (String) request.get("name"),
            (String) request.get("description"),
            new BigDecimal(request.get("price").toString()),
            (Integer) request.get("preparationTime"),
            correlationId
        );
        
        return ResponseEntity.ok(menuItem);
    }
    
    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantService.getAllRestaurants());
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<Restaurant>> getActiveRestaurants() {
        return ResponseEntity.ok(restaurantService.getActiveRestaurants());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurant(@PathVariable Long id) {
        return restaurantService.getRestaurantById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/menu-items")
    public ResponseEntity<List<MenuItem>> getMenuItems(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.getMenuItemsByRestaurant(id));
    }
    
    @GetMapping("/{id}/menu-items/available")
    public ResponseEntity<List<MenuItem>> getAvailableMenuItems(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.getAvailableMenuItems(id));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> searchRestaurants(@RequestParam String q) {
        return ResponseEntity.ok(restaurantService.searchRestaurants(q));
    }
    
    // Event sourcing endpoints
    @GetMapping("/{id}/events")
    public ResponseEntity<List<RestaurantEvent>> getRestaurantEvents(@PathVariable Long id) {
        return ResponseEntity.ok(eventStoreService.getEvents(id.toString()));
    }
    
    @GetMapping("/events/type/{eventType}")
    public ResponseEntity<List<RestaurantEvent>> getEventsByType(@PathVariable String eventType) {
        return ResponseEntity.ok(eventStoreService.getEventsByType(eventType));
    }
    
    @GetMapping("/events/correlation/{correlationId}")
    public ResponseEntity<List<RestaurantEvent>> getEventsByCorrelationId(@PathVariable String correlationId) {
        return ResponseEntity.ok(eventStoreService.getEventsByCorrelationId(correlationId));
    }
}
