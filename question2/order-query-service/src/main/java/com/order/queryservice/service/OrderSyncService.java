package com.order.queryservice.service;

import com.order.queryservice.model.OrderView;
import com.order.queryservice.model.OrderStatus;
import com.order.queryservice.repository.OrderViewRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@RestController
@RequestMapping("/api/sync")
@CrossOrigin(origins = "*")
public class OrderSyncService {

    private static final Logger logger = LoggerFactory.getLogger(OrderSyncService.class);

    @Autowired
    private OrderViewRepository orderViewRepository;

    @PostMapping("/orders")
    public ResponseEntity<Map<String, Object>> syncOrder(@RequestBody Map<String, Object> orderData) {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received order sync request: {}", orderData);

            // Extract data from the command service
            Number orderIdNum = (Number) orderData.get("id");
            Long orderId = orderIdNum.longValue();
            String customerName = (String) orderData.get("customerName");
            String productName = (String) orderData.get("productName");
            Number quantityNum = (Number) orderData.get("quantity");
            Integer quantity = quantityNum.intValue();
            Number priceNum = (Number) orderData.get("price");
            BigDecimal price = new BigDecimal(priceNum.toString());
            Number totalAmountNum = (Number) orderData.get("totalAmount");
            BigDecimal totalAmount = new BigDecimal(totalAmountNum.toString());
            String statusStr = (String) orderData.get("status");
            OrderStatus status = OrderStatus.valueOf(statusStr);

            // Parse dates
            String createdAtStr = (String) orderData.get("createdAt");
            String updatedAtStr = (String) orderData.get("updatedAt");
            LocalDateTime createdAt = LocalDateTime.parse(createdAtStr);
            LocalDateTime updatedAt = updatedAtStr != null ? LocalDateTime.parse(updatedAtStr) : createdAt;

            // Check if order view already exists
            Optional<OrderView> existingOrderView = orderViewRepository.findByOrderId(orderId);

            OrderView orderView;
            if (existingOrderView.isPresent()) {
                // Update existing order view
                orderView = existingOrderView.get();
                orderView.setCustomerName(customerName);
                orderView.setProductName(productName);
                orderView.setQuantity(quantity);
                orderView.setPrice(price);
                orderView.setTotalAmount(totalAmount);
                orderView.setStatus(status);
                orderView.setUpdatedAt(updatedAt);

                logger.info("Updating existing order view for order ID: {}", orderId);
            } else {
                // Create new order view
                orderView = new OrderView(orderId, customerName, productName, quantity,
                        price, totalAmount, status, createdAt, updatedAt);

                // Add some additional query-optimized fields
                orderView.setCustomerEmail(customerName.toLowerCase().replace(" ", ".") + "@example.com");
                orderView.setShippingAddress("123 Main St, City, State 12345");

                logger.info("Creating new order view for order ID: {}", orderId);
            }

            OrderView savedOrderView = orderViewRepository.save(orderView);

            response.put("success", true);
            response.put("message", "Order synchronized successfully");
            response.put("data", savedOrderView);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error synchronizing order: {}", e.getMessage(), e);

            response.put("success", false);
            response.put("message", "Failed to synchronize order: " + e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> syncHealth() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Order Sync Service");
        response.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.ok(response);
    }
}
