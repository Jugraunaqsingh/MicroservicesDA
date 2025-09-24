package com.fooddelivery.restaurant.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fooddelivery.restaurant.event.DomainEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class SimpleEventPublisher extends EventPublisherService {

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public void publishEvent(DomainEvent event) {
        try {
            String eventJson = objectMapper.writeValueAsString(event);

            System.out.println("🔔".repeat(50));
            System.out.println("📢 EVENT PUBLISHED (Simple Mode)");
            System.out.println("Event Type: " + event.getEventType());
            System.out.println("Aggregate ID: " + event.getAggregateId());
            System.out.println("Correlation ID: " + event.getCorrelationId());
            System.out.println("Timestamp: " + event.getTimestamp());
            System.out.println("Event Data:");
            System.out.println(eventJson);
            System.out.println("🔔".repeat(50));

        } catch (Exception e) {
            System.err.println("❌ Failed to publish event: " + e.getMessage());
        }
    }
}
