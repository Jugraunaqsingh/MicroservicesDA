package com.fooddelivery.order.event;

import java.math.BigDecimal;

public class ProcessPaymentEvent {
    private String sagaId;
    private Long orderId;
    private BigDecimal amount;
    private String correlationId;
    
    public ProcessPaymentEvent() {}
    
    public ProcessPaymentEvent(String sagaId, Long orderId, BigDecimal amount, String correlationId) {
        this.sagaId = sagaId;
        this.orderId = orderId;
        this.amount = amount;
        this.correlationId = correlationId;
    }
    
    // Getters and Setters
    public String getSagaId() { return sagaId; }
    public void setSagaId(String sagaId) { this.sagaId = sagaId; }
    
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}
