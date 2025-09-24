package com.order.commandservice.controller;

import com.order.commandservice.dto.CreateOrderRequest;
import com.order.commandservice.dto.UpdateOrderStatusRequest;
import com.order.commandservice.model.Order;
import com.order.commandservice.service.OrderCommandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/commands/orders")
@CrossOrigin(origins = "*")
public class OrderCommandController {

    private static final Logger logger = LoggerFactory.getLogger(OrderCommandController.class);

    @Autowired
    private OrderCommandService orderCommandService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody CreateOrderRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received create order request: {}", request);

            Order order = new Order(
                    request.getCustomerName(),
                    request.getProductName(),
                    request.getQuantity(),
                    request.getPrice());

            Order createdOrder = orderCommandService.createOrder(order);

            response.put("success", true);
            response.put("message", "Order created successfully");
            response.put("data", createdOrder);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            logger.error("Error creating order: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<Map<String, Object>> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestBody UpdateOrderStatusRequest request) {

        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received update order status request for order {} to {}", orderId, request.getStatus());

            Order updatedOrder = orderCommandService.updateOrderStatus(orderId, request.getStatus());

            response.put("success", true);
            response.put("message", "Order status updated successfully");
            response.put("data", updatedOrder);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error updating order status: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Map<String, Object>> cancelOrder(@PathVariable Long orderId) {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received cancel order request for order {}", orderId);

            Order cancelledOrder = orderCommandService.cancelOrder(orderId);

            response.put("success", true);
            response.put("message", "Order cancelled successfully");
            response.put("data", cancelledOrder);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error cancelling order: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Order Command Service");
        response.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.ok(response);
    }
}
