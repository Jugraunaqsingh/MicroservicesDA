package com.fooddelivery.order.controller;

import com.fooddelivery.order.model.Order;
import com.fooddelivery.order.model.SagaTransaction;
import com.fooddelivery.order.repository.SagaTransactionRepository;
import com.fooddelivery.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private SagaTransactionRepository sagaRepository;
    
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Map<String, Object> request) {
        String correlationId = (String) request.getOrDefault("correlationId", UUID.randomUUID().toString());
        
        Order order = orderService.createOrder(
            (String) request.get("customerId"),
            ((Number) request.get("restaurantId")).longValue(),
            (String) request.get("deliveryAddress"),
            (List<Map<String, Object>>) request.get("items"),
            correlationId
        );
        
        return ResponseEntity.ok(order);
    }
    
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Order>> getOrdersByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerId));
    }
    
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Order>> getOrdersByRestaurant(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(orderService.getOrdersByRestaurant(restaurantId));
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByStatus(@PathVariable String status) {
        Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
        return ResponseEntity.ok(orderService.getOrdersByStatus(orderStatus));
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        Order.OrderStatus status = Order.OrderStatus.valueOf(request.get("status").toUpperCase());
        Order order = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(order);
    }
    
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return ResponseEntity.ok().build();
    }
    
    // Saga endpoints
    @GetMapping("/{id}/saga")
    public ResponseEntity<List<SagaTransaction>> getOrderSagas(@PathVariable Long id) {
        return ResponseEntity.ok(sagaRepository.findByOrderId(id));
    }
    
    @GetMapping("/sagas")
    public ResponseEntity<List<SagaTransaction>> getAllSagas() {
        return ResponseEntity.ok(sagaRepository.findAll());
    }
    
    @GetMapping("/sagas/status/{status}")
    public ResponseEntity<List<SagaTransaction>> getSagasByStatus(@PathVariable String status) {
        SagaTransaction.SagaStatus sagaStatus = SagaTransaction.SagaStatus.valueOf(status.toUpperCase());
        return ResponseEntity.ok(sagaRepository.findByStatus(sagaStatus));
    }
}
