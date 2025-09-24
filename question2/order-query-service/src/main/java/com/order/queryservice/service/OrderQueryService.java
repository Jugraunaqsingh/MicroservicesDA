package com.order.queryservice.service;

import com.order.queryservice.model.OrderView;
import com.order.queryservice.model.OrderStatus;
import com.order.queryservice.repository.OrderViewRepository;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderQueryService {

    private static final Logger logger = LoggerFactory.getLogger(OrderQueryService.class);

    @Autowired
    private OrderViewRepository orderViewRepository;

    @Bulkhead(name = "orderQuery", fallbackMethod = "getAllOrdersFallback")
    public List<OrderView> getAllOrders() {
        logger.info("Fetching all orders");

        try {
            // Simulate some processing time
            Thread.sleep(50);

            List<OrderView> orders = orderViewRepository.findAll();
            logger.info("Found {} orders", orders.size());

            return orders;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Query interrupted", e);
        } catch (Exception e) {
            logger.error("Error fetching all orders: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch orders", e);
        }
    }

    @Bulkhead(name = "orderQuery", fallbackMethod = "getOrderByIdFallback")
    public Optional<OrderView> getOrderById(Long orderId) {
        logger.info("Fetching order with ID: {}", orderId);

        try {
            Thread.sleep(30);

            Optional<OrderView> order = orderViewRepository.findByOrderId(orderId);
            logger.info("Order found: {}", order.isPresent());

            return order;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Query interrupted", e);
        } catch (Exception e) {
            logger.error("Error fetching order by ID: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch order", e);
        }
    }

    @Bulkhead(name = "orderQuery", fallbackMethod = "getOrdersByCustomerFallback")
    public List<OrderView> getOrdersByCustomer(String customerName) {
        logger.info("Fetching orders for customer: {}", customerName);

        try {
            Thread.sleep(40);

            List<OrderView> orders = orderViewRepository.findByCustomerName(customerName);
            logger.info("Found {} orders for customer {}", orders.size(), customerName);

            return orders;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Query interrupted", e);
        } catch (Exception e) {
            logger.error("Error fetching orders by customer: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch orders", e);
        }
    }

    @Bulkhead(name = "orderQuery", fallbackMethod = "getOrdersByStatusFallback")
    public List<OrderView> getOrdersByStatus(OrderStatus status) {
        logger.info("Fetching orders with status: {}", status);

        try {
            Thread.sleep(35);

            List<OrderView> orders = orderViewRepository.findByStatus(status);
            logger.info("Found {} orders with status {}", orders.size(), status);

            return orders;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Query interrupted", e);
        } catch (Exception e) {
            logger.error("Error fetching orders by status: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch orders", e);
        }
    }

    @Bulkhead(name = "orderQuery", fallbackMethod = "searchOrdersFallback")
    public List<OrderView> searchOrders(String searchTerm) {
        logger.info("Searching orders with term: {}", searchTerm);

        try {
            Thread.sleep(60);

            List<OrderView> orders = orderViewRepository
                    .findByCustomerNameOrProductNameContainingIgnoreCase(searchTerm);
            logger.info("Found {} orders matching search term", orders.size());

            return orders;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Search interrupted", e);
        } catch (Exception e) {
            logger.error("Error searching orders: {}", e.getMessage());
            throw new RuntimeException("Failed to search orders", e);
        }
    }

    @Bulkhead(name = "orderQuery", fallbackMethod = "getRecentOrdersFallback")
    public List<OrderView> getRecentOrders() {
        logger.info("Fetching recent orders");

        try {
            Thread.sleep(45);

            List<OrderView> orders = orderViewRepository.findTop10ByOrderByCreatedAtDesc();
            logger.info("Found {} recent orders", orders.size());

            return orders;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Query interrupted", e);
        } catch (Exception e) {
            logger.error("Error fetching recent orders: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch recent orders", e);
        }
    }

    @Bulkhead(name = "orderQuery", fallbackMethod = "getOrdersByAmountRangeFallback")
    public List<OrderView> getOrdersByAmountRange(BigDecimal minAmount, BigDecimal maxAmount) {
        logger.info("Fetching orders with amount between {} and {}", minAmount, maxAmount);

        try {
            Thread.sleep(55);

            List<OrderView> orders = orderViewRepository.findByTotalAmountBetween(minAmount, maxAmount);
            logger.info("Found {} orders in amount range", orders.size());

            return orders;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Query interrupted", e);
        } catch (Exception e) {
            logger.error("Error fetching orders by amount range: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch orders", e);
        }
    }

    // Fallback methods
    public List<OrderView> getAllOrdersFallback(Exception ex) {
        logger.error("Bulkhead fallback for getAllOrders: {}", ex.getMessage());
        throw new RuntimeException("Query service temporarily unavailable. Please try again later.");
    }

    public Optional<OrderView> getOrderByIdFallback(Long orderId, Exception ex) {
        logger.error("Bulkhead fallback for getOrderById: {}", ex.getMessage());
        throw new RuntimeException("Query service temporarily unavailable. Please try again later.");
    }

    public List<OrderView> getOrdersByCustomerFallback(String customerName, Exception ex) {
        logger.error("Bulkhead fallback for getOrdersByCustomer: {}", ex.getMessage());
        throw new RuntimeException("Query service temporarily unavailable. Please try again later.");
    }

    public List<OrderView> getOrdersByStatusFallback(OrderStatus status, Exception ex) {
        logger.error("Bulkhead fallback for getOrdersByStatus: {}", ex.getMessage());
        throw new RuntimeException("Query service temporarily unavailable. Please try again later.");
    }

    public List<OrderView> searchOrdersFallback(String searchTerm, Exception ex) {
        logger.error("Bulkhead fallback for searchOrders: {}", ex.getMessage());
        throw new RuntimeException("Query service temporarily unavailable. Please try again later.");
    }

    public List<OrderView> getRecentOrdersFallback(Exception ex) {
        logger.error("Bulkhead fallback for getRecentOrders: {}", ex.getMessage());
        throw new RuntimeException("Query service temporarily unavailable. Please try again later.");
    }

    public List<OrderView> getOrdersByAmountRangeFallback(BigDecimal minAmount, BigDecimal maxAmount, Exception ex) {
        logger.error("Bulkhead fallback for getOrdersByAmountRange: {}", ex.getMessage());
        throw new RuntimeException("Query service temporarily unavailable. Please try again later.");
    }
}
