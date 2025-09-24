package com.fooddelivery.order.event;

public class ReserveRestaurantEvent {
    private String sagaId;
    private Long orderId;
    private Long restaurantId;
    private String correlationId;
    
    public ReserveRestaurantEvent() {}
    
    public ReserveRestaurantEvent(String sagaId, Long orderId, Long restaurantId, String correlationId) {
        this.sagaId = sagaId;
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.correlationId = correlationId;
    }
    
    // Getters and Setters
    public String getSagaId() { return sagaId; }
    public void setSagaId(String sagaId) { this.sagaId = sagaId; }
    
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    
    public Long getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }
    
    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}
