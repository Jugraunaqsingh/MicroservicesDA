package com.fooddelivery.delivery.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fooddelivery.delivery.model.Delivery;
import com.fooddelivery.delivery.model.Driver;
import com.fooddelivery.delivery.repository.DeliveryRepository;
import com.fooddelivery.delivery.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private ObjectMapper objectMapper;

    public Delivery assignDelivery(Long orderId, String deliveryAddress, String correlationId) {
        // Find available driver
        Optional<Driver> availableDriver = driverRepository.findFirstAvailableDriver();

        if (availableDriver.isEmpty()) {
            throw new RuntimeException("No available drivers");
        }

        Driver driver = availableDriver.get();

        // Create delivery
        Delivery delivery = new Delivery(orderId, deliveryAddress, correlationId);
        delivery.setDriverId(driver.getId());
        delivery.setDriverName(driver.getName());
        delivery.setStatus(Delivery.DeliveryStatus.ASSIGNED);

        // Update driver status
        driver.setStatus(Driver.DriverStatus.BUSY);
        driverRepository.save(driver);

        delivery = deliveryRepository.save(delivery);

        // Log delivery assignment
        System.out.println("🚚 Delivery assigned: Order " + orderId + " to driver " + driver.getName());

        return delivery;
    }

    public Delivery updateDeliveryStatus(Long deliveryId, Delivery.DeliveryStatus status) {
        Optional<Delivery> deliveryOpt = deliveryRepository.findById(deliveryId);
        if (deliveryOpt.isEmpty()) {
            throw new RuntimeException("Delivery not found");
        }

        Delivery delivery = deliveryOpt.get();
        Delivery.DeliveryStatus oldStatus = delivery.getStatus();
        delivery.setStatus(status);

        // If delivery is completed or cancelled, make driver available
        if (status == Delivery.DeliveryStatus.DELIVERED || status == Delivery.DeliveryStatus.CANCELLED) {
            if (delivery.getDriverId() != null) {
                Optional<Driver> driverOpt = driverRepository.findById(delivery.getDriverId());
                if (driverOpt.isPresent()) {
                    Driver driver = driverOpt.get();
                    driver.setStatus(Driver.DriverStatus.AVAILABLE);
                    driverRepository.save(driver);
                }
            }

            if (status == Delivery.DeliveryStatus.DELIVERED) {
                delivery.setActualDeliveryTime(LocalDateTime.now());
            }
        }

        delivery = deliveryRepository.save(delivery);

        // Log status change
        System.out.println(
                "📋 Delivery status changed: " + oldStatus + " → " + status + " for order " + delivery.getOrderId());

        return delivery;
    }

    public void cancelDelivery(Long orderId, String correlationId) {
        Optional<Delivery> deliveryOpt = deliveryRepository.findByOrderId(orderId);
        if (deliveryOpt.isPresent()) {
            Delivery delivery = deliveryOpt.get();
            updateDeliveryStatus(delivery.getId(), Delivery.DeliveryStatus.CANCELLED);

            System.out.println("❌ Delivery cancelled for order: " + orderId);
        }
    }

    public Driver createDriver(String name, String email, String phone, String vehicleType, String licensePlate) {
        Driver driver = new Driver(name, email, phone, vehicleType, licensePlate);
        return driverRepository.save(driver);
    }

    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    public List<Delivery> getDeliveriesByDriver(Long driverId) {
        return deliveryRepository.findByDriverId(driverId);
    }

    public List<Delivery> getDeliveriesByStatus(Delivery.DeliveryStatus status) {
        return deliveryRepository.findByStatus(status);
    }

    public Optional<Delivery> getDeliveryByOrderId(Long orderId) {
        return deliveryRepository.findByOrderId(orderId);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public List<Driver> getDriversByStatus(Driver.DriverStatus status) {
        return driverRepository.findByStatus(status);
    }

}
