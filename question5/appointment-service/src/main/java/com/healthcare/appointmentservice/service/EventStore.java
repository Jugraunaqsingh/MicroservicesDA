package com.healthcare.appointmentservice.service;

import com.healthcare.appointmentservice.model.AppointmentEvent;
import com.healthcare.appointmentservice.repository.AppointmentEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventStore {

    @Autowired
    private AppointmentEventRepository eventRepository;

    public void saveEvent(String aggregateId, String eventType, String eventData) {
        Long version = eventRepository.countByAggregateId(aggregateId) + 1;
        AppointmentEvent event = new AppointmentEvent(aggregateId, eventType, eventData, version);
        eventRepository.save(event);
    }

    public List<AppointmentEvent> getEvents(String aggregateId) {
        return eventRepository.findByAggregateIdOrderByVersionAsc(aggregateId);
    }

    public List<AppointmentEvent> getAllEvents() {
        return eventRepository.findAllByOrderByTimestampDesc();
    }
}
