package com.fooddelivery.order.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "saga_transactions")
public class SagaTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "saga_id", nullable = false, unique = true)
    private String sagaId;
    
    @Column(name = "order_id", nullable = false)
    private Long orderId;
    
    @Enumerated(EnumType.STRING)
    private SagaStatus status;
    
    @Enumerated(EnumType.STRING)
    private SagaStep currentStep;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "correlation_id")
    private String correlationId;
    
    private String errorMessage;
    
    // Constructors
    public SagaTransaction() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = SagaStatus.STARTED;
        this.currentStep = SagaStep.VALIDATE_ORDER;
    }
    
    public SagaTransaction(String sagaId, Long orderId, String correlationId) {
        this();
        this.sagaId = sagaId;
        this.orderId = orderId;
        this.correlationId = correlationId;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getSagaId() { return sagaId; }
    public void setSagaId(String sagaId) { this.sagaId = sagaId; }
    
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public SagaStatus getStatus() { return status; }
    public void setStatus(SagaStatus status) { 
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
    
    public SagaStep getCurrentStep() { return currentStep; }
    public void setCurrentStep(SagaStep currentStep) { 
        this.currentStep = currentStep;
        this.updatedAt = LocalDateTime.now();
    }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
    
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    
    public enum SagaStatus {
        STARTED, IN_PROGRESS, COMPLETED, FAILED, COMPENSATING, COMPENSATED
    }
    
    public enum SagaStep {
        VALIDATE_ORDER, RESERVE_RESTAURANT, ASSIGN_DELIVERY, PROCESS_PAYMENT, CONFIRM_ORDER, COMPLETED
    }
}
