package com.fooddelivery.order.event;

public class CancelDeliveryEvent {
    private String sagaId;
    private Long orderId;
    private String correlationId;
    
    public CancelDeliveryEvent() {}
    
    public CancelDeliveryEvent(String sagaId, Long orderId, String correlationId) {
        this.sagaId = sagaId;
        this.orderId = orderId;
        this.correlationId = correlationId;
    }
    
    // Getters and Setters
    public String getSagaId() { return sagaId; }
    public void setSagaId(String sagaId) { this.sagaId = sagaId; }
    
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}
