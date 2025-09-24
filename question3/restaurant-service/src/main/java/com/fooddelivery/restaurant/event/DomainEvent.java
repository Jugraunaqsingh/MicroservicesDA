package com.fooddelivery.restaurant.event;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class DomainEvent {
    private final String eventId;
    private final String aggregateId;
    private final LocalDateTime timestamp;
    private final String correlationId;
    
    public DomainEvent(String aggregateId, String correlationId) {
        this.eventId = UUID.randomUUID().toString();
        this.aggregateId = aggregateId;
        this.timestamp = LocalDateTime.now();
        this.correlationId = correlationId;
    }
    
    public String getEventId() { return eventId; }
    public String getAggregateId() { return aggregateId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getCorrelationId() { return correlationId; }
    
    public abstract String getEventType();
}
