package com.order.queryservice.controller;

import com.order.queryservice.model.OrderView;
import com.order.queryservice.model.OrderStatus;
import com.order.queryservice.service.OrderQueryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/queries/orders")
@CrossOrigin(origins = "*")
public class OrderQueryController {

    private static final Logger logger = LoggerFactory.getLogger(OrderQueryController.class);

    @Autowired
    private OrderQueryService orderQueryService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllOrders() {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received request to fetch all orders");

            List<OrderView> orders = orderQueryService.getAllOrders();

            response.put("success", true);
            response.put("message", "Orders fetched successfully");
            response.put("data", orders);
            response.put("count", orders.size());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error fetching all orders: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Map<String, Object>> getOrderById(@PathVariable Long orderId) {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received request to fetch order with ID: {}", orderId);

            Optional<OrderView> order = orderQueryService.getOrderById(orderId);

            if (order.isPresent()) {
                response.put("success", true);
                response.put("message", "Order found");
                response.put("data", order.get());
                response.put("timestamp", System.currentTimeMillis());

                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Order not found");
                response.put("timestamp", System.currentTimeMillis());

                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

        } catch (Exception e) {
            logger.error("Error fetching order by ID: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/customer/{customerName}")
    public ResponseEntity<Map<String, Object>> getOrdersByCustomer(@PathVariable String customerName) {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received request to fetch orders for customer: {}", customerName);

            List<OrderView> orders = orderQueryService.getOrdersByCustomer(customerName);

            response.put("success", true);
            response.put("message", "Orders fetched successfully");
            response.put("data", orders);
            response.put("count", orders.size());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error fetching orders by customer: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getOrdersByStatus(@PathVariable OrderStatus status) {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received request to fetch orders with status: {}", status);

            List<OrderView> orders = orderQueryService.getOrdersByStatus(status);

            response.put("success", true);
            response.put("message", "Orders fetched successfully");
            response.put("data", orders);
            response.put("count", orders.size());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error fetching orders by status: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchOrders(@RequestParam String q) {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received search request with query: {}", q);

            List<OrderView> orders = orderQueryService.searchOrders(q);

            response.put("success", true);
            response.put("message", "Search completed successfully");
            response.put("data", orders);
            response.put("count", orders.size());
            response.put("query", q);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error searching orders: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/recent")
    public ResponseEntity<Map<String, Object>> getRecentOrders() {
        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received request to fetch recent orders");

            List<OrderView> orders = orderQueryService.getRecentOrders();

            response.put("success", true);
            response.put("message", "Recent orders fetched successfully");
            response.put("data", orders);
            response.put("count", orders.size());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error fetching recent orders: {}", e.getMessage());

            response.put("success", false);
            response.put("message", e.getMessage());
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/amount-range")
    public ResponseEntity<Map<String, Object>> getOrdersByAmountRange(
            @RequestParam BigDecimal minAmount,
            @RequestParam BigDecimal maxAmount) {

        Map<String, Object> response = new HashMap<>();

        try {
            logger.info("Received request to fetch orders with amount between {} and {}", minAmount, maxAmount);

            List<OrderView> orders = orderQueryService.getOrdersByAmountRange(minAmount, maxAmount);

            response.put("success", true);
            response.put("message", "Orders fetched successfully");
            response.put("data", orders);
            response.put("count", orders.size());
            response.put("minAmount", minAmount);
            response.put("maxAmount", maxAmount);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error fetching orders by amount range: {}", e.getMessage());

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
        response.put("service", "Order Query Service");
        response.put("timestamp", System.currentTimeMillis());

        return ResponseEntity.ok(response);
    }
}
