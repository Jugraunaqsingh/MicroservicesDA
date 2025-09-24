package com.fooddelivery.order.repository;

import com.fooddelivery.order.model.SagaTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SagaTransactionRepository extends JpaRepository<SagaTransaction, Long> {
    SagaTransaction findBySagaId(String sagaId);
    List<SagaTransaction> findByOrderId(Long orderId);
    List<SagaTransaction> findByStatus(SagaTransaction.SagaStatus status);
    List<SagaTransaction> findByCorrelationId(String correlationId);
}
