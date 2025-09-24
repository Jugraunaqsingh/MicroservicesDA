package com.fooddelivery.restaurant.repository;

import com.fooddelivery.restaurant.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    List<Restaurant> findByStatus(Restaurant.RestaurantStatus status);
    
    @Query("SELECT r FROM Restaurant r WHERE r.name LIKE %?1% OR r.address LIKE %?1%")
    List<Restaurant> findByNameOrAddressContaining(String searchTerm);
    
    List<Restaurant> findByStatusAndAddressContaining(Restaurant.RestaurantStatus status, String location);
}
