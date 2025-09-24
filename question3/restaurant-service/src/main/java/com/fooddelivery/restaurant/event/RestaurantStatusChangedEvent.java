package com.fooddelivery.restaurant.event;

import com.fooddelivery.restaurant.model.Restaurant.RestaurantStatus;

public class RestaurantStatusChangedEvent extends DomainEvent {
    private final RestaurantStatus oldStatus;
    private final RestaurantStatus newStatus;
    
    public RestaurantStatusChangedEvent(String aggregateId, RestaurantStatus oldStatus, RestaurantStatus newStatus, String correlationId) {
        super(aggregateId, correlationId);
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
    }
    
    @Override
    public String getEventType() {
        return "RestaurantStatusChanged";
    }
    
    public RestaurantStatus getOldStatus() { return oldStatus; }
    public RestaurantStatus getNewStatus() { return newStatus; }
}
