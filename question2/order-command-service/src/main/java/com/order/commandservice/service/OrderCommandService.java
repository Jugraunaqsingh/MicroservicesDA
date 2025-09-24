package com.order.commandservice.service;

import com.order.commandservice.model.Order;
import com.order.commandservice.model.OrderStatus;
import com.order.commandservice.repository.OrderRepository;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class OrderCommandService {

    private static final Logger logger = LoggerFactory.getLogger(OrderCommandService.class);

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private QuerySyncService querySyncService;

    @Bulkhead(name = "orderCommand", fallbackMethod = "createOrderFallback")
    @Transactional
    public Order createOrder(Order order) {
        logger.info("Creating order for customer: {}", order.getCustomerName());

        try {
            // Simulate some processing time
            Thread.sleep(100);

            Order savedOrder = orderRepository.save(order);
            logger.info("Order created successfully with ID: {}", savedOrder.getId());

            // Sync to query service (CQRS pattern)
            querySyncService.syncOrderToQueryService(savedOrder);

            return savedOrder;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Order creation interrupted", e);
        } catch (Exception e) {
            logger.error("Error creating order: {}", e.getMessage());
            throw new RuntimeException("Failed to create order", e);
        }
    }

    @Bulkhead(name = "orderCommand", fallbackMethod = "updateOrderStatusFallback")
    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        logger.info("Updating order {} status to {}", orderId, status);

        try {
            // Simulate some processing time
            Thread.sleep(50);

            Optional<Order> orderOpt = orderRepository.findById(orderId);
            if (orderOpt.isEmpty()) {
                throw new RuntimeException("Order not found with ID: " + orderId);
            }

            Order order = orderOpt.get();
            order.setStatus(status);
            Order updatedOrder = orderRepository.save(order);

            // Sync to query service (CQRS pattern)
            querySyncService.syncOrderToQueryService(updatedOrder);

            logger.info("Order status updated successfully");
            return updatedOrder;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Order update interrupted", e);
        } catch (Exception e) {
            logger.error("Error updating order status: {}", e.getMessage());
            throw new RuntimeException("Failed to update order status", e);
        }
    }

    @Bulkhead(name = "orderCommand", fallbackMethod = "cancelOrderFallback")
    @Transactional
    public Order cancelOrder(Long orderId) {
        logger.info("Cancelling order with ID: {}", orderId);

        try {
            Optional<Order> orderOpt = orderRepository.findById(orderId);
            if (orderOpt.isEmpty()) {
                throw new RuntimeException("Order not found with ID: " + orderId);
            }

            Order order = orderOpt.get();
            if (order.getStatus() == OrderStatus.DELIVERED) {
                throw new RuntimeException("Cannot cancel delivered order");
            }

            order.setStatus(OrderStatus.CANCELLED);
            Order cancelledOrder = orderRepository.save(order);

            // Sync to query service (CQRS pattern)
            querySyncService.syncOrderToQueryService(cancelledOrder);

            logger.info("Order cancelled successfully");
            return cancelledOrder;
        } catch (Exception e) {
            logger.error("Error cancelling order: {}", e.getMessage());
            throw new RuntimeException("Failed to cancel order", e);
        }
    }

    // Fallback methods for Bulkhead
    public Order createOrderFallback(Order order, Exception ex) {
        logger.error("Bulkhead fallback for createOrder: {}", ex.getMessage());
        throw new RuntimeException("Service temporarily unavailable. Please try again later.");
    }

    public Order updateOrderStatusFallback(Long orderId, OrderStatus status, Exception ex) {
        logger.error("Bulkhead fallback for updateOrderStatus: {}", ex.getMessage());
        throw new RuntimeException("Service temporarily unavailable. Please try again later.");
    }

    public Order cancelOrderFallback(Long orderId, Exception ex) {
        logger.error("Bulkhead fallback for cancelOrder: {}", ex.getMessage());
        throw new RuntimeException("Service temporarily unavailable. Please try again later.");
    }
}
