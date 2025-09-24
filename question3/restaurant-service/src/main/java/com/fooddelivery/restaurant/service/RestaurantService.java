package com.fooddelivery.restaurant.service;

import com.fooddelivery.restaurant.event.*;
import com.fooddelivery.restaurant.model.MenuItem;
import com.fooddelivery.restaurant.model.Restaurant;
import com.fooddelivery.restaurant.repository.MenuItemRepository;
import com.fooddelivery.restaurant.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class RestaurantService {
    
    @Autowired
    private RestaurantRepository restaurantRepository;
    
    @Autowired
    private MenuItemRepository menuItemRepository;
    
    @Autowired
    private EventStoreService eventStoreService;
    
    public Restaurant createRestaurant(String name, String address, String phone, String email, String correlationId) {
        Restaurant restaurant = new Restaurant(name, address, phone, email);
        restaurant = restaurantRepository.save(restaurant);
        
        // Create and store event
        RestaurantCreatedEvent event = new RestaurantCreatedEvent(
            restaurant.getId().toString(), name, address, phone, email, correlationId
        );
        eventStoreService.saveEvent(event);
        
        return restaurant;
    }
    
    public Restaurant updateRestaurantStatus(Long restaurantId, Restaurant.RestaurantStatus newStatus, String correlationId) {
        Optional<Restaurant> restaurantOpt = restaurantRepository.findById(restaurantId);
        if (restaurantOpt.isEmpty()) {
            throw new RuntimeException("Restaurant not found");
        }
        
        Restaurant restaurant = restaurantOpt.get();
        Restaurant.RestaurantStatus oldStatus = restaurant.getStatus();
        restaurant.setStatus(newStatus);
        restaurant = restaurantRepository.save(restaurant);
        
        // Create and store event
        RestaurantStatusChangedEvent event = new RestaurantStatusChangedEvent(
            restaurant.getId().toString(), oldStatus, newStatus, correlationId
        );
        eventStoreService.saveEvent(event);
        
        return restaurant;
    }
    
    public MenuItem addMenuItem(Long restaurantId, String name, String description, BigDecimal price, Integer preparationTime, String correlationId) {
        Optional<Restaurant> restaurantOpt = restaurantRepository.findById(restaurantId);
        if (restaurantOpt.isEmpty()) {
            throw new RuntimeException("Restaurant not found");
        }
        
        Restaurant restaurant = restaurantOpt.get();
        MenuItem menuItem = new MenuItem(name, description, price, preparationTime, restaurant);
        menuItem = menuItemRepository.save(menuItem);
        
        // Create and store event
        MenuItemAddedEvent event = new MenuItemAddedEvent(
            restaurant.getId().toString(), menuItem.getId().toString(), 
            name, description, price, preparationTime, correlationId
        );
        eventStoreService.saveEvent(event);
        
        return menuItem;
    }
    
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
    
    public List<Restaurant> getActiveRestaurants() {
        return restaurantRepository.findByStatus(Restaurant.RestaurantStatus.ACTIVE);
    }
    
    public Optional<Restaurant> getRestaurantById(Long id) {
        return restaurantRepository.findById(id);
    }
    
    public List<MenuItem> getMenuItemsByRestaurant(Long restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }
    
    public List<MenuItem> getAvailableMenuItems(Long restaurantId) {
        return menuItemRepository.findByRestaurantIdAndStatus(restaurantId, MenuItem.ItemStatus.AVAILABLE);
    }
    
    public List<Restaurant> searchRestaurants(String searchTerm) {
        return restaurantRepository.findByNameOrAddressContaining(searchTerm);
    }
}
