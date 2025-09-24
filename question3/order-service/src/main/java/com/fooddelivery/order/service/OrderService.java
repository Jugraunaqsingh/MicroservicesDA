package com.fooddelivery.order.service;

import com.fooddelivery.order.model.Order;
import com.fooddelivery.order.model.OrderItem;
import com.fooddelivery.order.repository.OrderRepository;
import com.fooddelivery.order.service.SimpleSagaOrchestrator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private SimpleSagaOrchestrator sagaOrchestrator;

    public Order createOrder(String customerId, Long restaurantId, String deliveryAddress,
            List<Map<String, Object>> items, String correlationId) {

        if (correlationId == null) {
            correlationId = UUID.randomUUID().toString();
        }

        Order order = new Order(customerId, restaurantId, deliveryAddress, correlationId);

        // Add order items
        for (Map<String, Object> itemData : items) {
            OrderItem item = new OrderItem(
                    ((Number) itemData.get("menuItemId")).longValue(),
                    (String) itemData.get("menuItemName"),
                    new java.math.BigDecimal(itemData.get("price").toString()),
                    (Integer) itemData.get("quantity"),
                    (String) itemData.get("notes"));
            order.addOrderItem(item);
        }

        order = orderRepository.save(order);

        // Start the saga orchestration
        sagaOrchestrator.startOrderSaga(order);

        return order;
    }

    public Order updateOrder(Order order) {
        return orderRepository.save(order);
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByRestaurant(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    public Order updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            throw new RuntimeException("Order not found");
        }

        Order order = orderOpt.get();
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public void cancelOrder(Long orderId) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            throw new RuntimeException("Order not found");
        }

        Order order = orderOpt.get();
        if (order.getStatus() != Order.OrderStatus.PENDING) {
            throw new RuntimeException("Cannot cancel order in status: " + order.getStatus());
        }

        order.setStatus(Order.OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
