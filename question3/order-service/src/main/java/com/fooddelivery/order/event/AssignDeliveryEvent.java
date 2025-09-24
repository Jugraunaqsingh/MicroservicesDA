package com.fooddelivery.order.event;

public class AssignDeliveryEvent {
    private String sagaId;
    private Long orderId;
    private String deliveryAddress;
    private String correlationId;
    
    public AssignDeliveryEvent() {}
    
    public AssignDeliveryEvent(String sagaId, Long orderId, String deliveryAddress, String correlationId) {
        this.sagaId = sagaId;
        this.orderId = orderId;
        this.deliveryAddress = deliveryAddress;
        this.correlationId = correlationId;
    }
    
    // Getters and Setters
    public String getSagaId() { return sagaId; }
    public void setSagaId(String sagaId) { this.sagaId = sagaId; }
    
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    
    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}
