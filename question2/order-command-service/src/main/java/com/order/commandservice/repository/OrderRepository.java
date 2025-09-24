package com.order.commandservice.repository;

import com.order.commandservice.model.Order;
import com.order.commandservice.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByCustomerName(String customerName);

    List<Order> findByCustomerNameAndStatus(String customerName, OrderStatus status);
}
