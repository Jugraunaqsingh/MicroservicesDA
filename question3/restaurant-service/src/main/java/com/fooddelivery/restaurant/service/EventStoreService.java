package com.fooddelivery.restaurant.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fooddelivery.restaurant.event.DomainEvent;
import com.fooddelivery.restaurant.model.RestaurantEvent;
import com.fooddelivery.restaurant.repository.RestaurantEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EventStoreService {
    
    @Autowired
    private RestaurantEventRepository eventRepository;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Autowired
    private EventPublisherService eventPublisher;
    
    public void saveEvent(DomainEvent event) {
        try {
            Long nextVersion = getNextEventVersion(event.getAggregateId());
            String eventData = objectMapper.writeValueAsString(event);
            
            RestaurantEvent restaurantEvent = new RestaurantEvent(
                event.getAggregateId(),
                event.getEventType(),
                eventData,
                nextVersion,
                event.getCorrelationId()
            );
            
            eventRepository.save(restaurantEvent);
            
            // Publish event to Kafka
            eventPublisher.publishEvent(event);
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to save event", e);
        }
    }
    
    public List<RestaurantEvent> getEvents(String aggregateId) {
        return eventRepository.findByAggregateIdOrderByEventVersionAsc(aggregateId);
    }
    
    public List<RestaurantEvent> getEventsAfterVersion(String aggregateId, Long version) {
        return eventRepository.findByAggregateIdAndEventVersionGreaterThanOrderByEventVersionAsc(aggregateId, version);
    }
    
    public List<RestaurantEvent> getEventsByType(String eventType) {
        return eventRepository.findByEventTypeOrderByTimestampDesc(eventType);
    }
    
    public List<RestaurantEvent> getEventsByCorrelationId(String correlationId) {
        return eventRepository.findByCorrelationIdOrderByTimestampAsc(correlationId);
    }
    
    private Long getNextEventVersion(String aggregateId) {
        List<RestaurantEvent> events = eventRepository.findByAggregateIdOrderByEventVersionAsc(aggregateId);
        return events.isEmpty() ? 1L : events.get(events.size() - 1).getEventVersion() + 1;
    }
}
