package com.order.queryservice.repository;

import com.order.queryservice.model.OrderView;
import com.order.queryservice.model.OrderStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderViewRepository extends MongoRepository<OrderView, String> {

    Optional<OrderView> findByOrderId(Long orderId);

    List<OrderView> findByCustomerName(String customerName);

    List<OrderView> findByStatus(OrderStatus status);

    List<OrderView> findByCustomerNameAndStatus(String customerName, OrderStatus status);

    List<OrderView> findByProductName(String productName);

    @Query("{ 'totalAmount' : { $gte : ?0, $lte : ?1 } }")
    List<OrderView> findByTotalAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);

    @Query("{ 'createdAt' : { $gte : ?0, $lte : ?1 } }")
    List<OrderView> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query("{ $or: [ { 'customerName': { $regex: ?0, $options: 'i' } }, { 'productName': { $regex: ?0, $options: 'i' } } ] }")
    List<OrderView> findByCustomerNameOrProductNameContainingIgnoreCase(String searchTerm);

    List<OrderView> findTop10ByOrderByCreatedAtDesc();

    long countByStatus(OrderStatus status);
}
