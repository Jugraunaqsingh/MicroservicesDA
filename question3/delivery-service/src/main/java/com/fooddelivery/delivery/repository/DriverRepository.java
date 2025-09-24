package com.fooddelivery.delivery.repository;

import com.fooddelivery.delivery.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    List<Driver> findByStatus(Driver.DriverStatus status);
    Optional<Driver> findByEmail(String email);
    
    @Query("SELECT d FROM Driver d WHERE d.status = 'AVAILABLE' ORDER BY d.id LIMIT 1")
    Optional<Driver> findFirstAvailableDriver();
}
