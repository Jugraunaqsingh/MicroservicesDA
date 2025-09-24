package com.healthcare.appointmentservice.service;

import com.healthcare.appointmentservice.dto.AppointmentCommand;
import com.healthcare.appointmentservice.model.Appointment;
import com.healthcare.appointmentservice.model.AppointmentEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    @Autowired
    private EventStore eventStore;

    private ObjectMapper objectMapper = new ObjectMapper();

    public String scheduleAppointment(AppointmentCommand command) {
        try {
            String appointmentId = UUID.randomUUID().toString();

            Appointment appointment = new Appointment(
                    appointmentId,
                    command.getPatientId(),
                    command.getDoctorName(),
                    command.getAppointmentTime(),
                    command.getReason());

            String eventData = objectMapper.writeValueAsString(Map.of(
                    "appointmentId", appointmentId,
                    "patientId", command.getPatientId(),
                    "doctorName", command.getDoctorName(),
                    "appointmentTime", command.getAppointmentTime().toString(),
                    "reason", command.getReason(),
                    "status", "SCHEDULED"));

            eventStore.saveEvent(appointmentId, "APPOINTMENT_SCHEDULED", eventData);
            return appointmentId;

        } catch (Exception e) {
            throw new RuntimeException("Failed to schedule appointment", e);
        }
    }

    public void updateAppointmentStatus(String appointmentId, String status, String notes) {
        try {
            String eventData = objectMapper.writeValueAsString(Map.of(
                    "appointmentId", appointmentId,
                    "status", status,
                    "notes", notes != null ? notes : "",
                    "timestamp", LocalDateTime.now().toString()));

            eventStore.saveEvent(appointmentId, "APPOINTMENT_STATUS_UPDATED", eventData);

        } catch (Exception e) {
            throw new RuntimeException("Failed to update appointment status", e);
        }
    }

    public void cancelAppointment(String appointmentId, String reason) {
        try {
            String eventData = objectMapper.writeValueAsString(Map.of(
                    "appointmentId", appointmentId,
                    "reason", reason,
                    "timestamp", LocalDateTime.now().toString()));

            eventStore.saveEvent(appointmentId, "APPOINTMENT_CANCELLED", eventData);

        } catch (Exception e) {
            throw new RuntimeException("Failed to cancel appointment", e);
        }
    }

    public Optional<Appointment> getAppointment(String appointmentId) {
        List<AppointmentEvent> events = eventStore.getEvents(appointmentId);
        if (events.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(rebuildAppointmentFromEvents(events));
    }

    public List<Appointment> getAllAppointments() {
        List<AppointmentEvent> allEvents = eventStore.getAllEvents();
        Map<String, List<AppointmentEvent>> eventsByAggregateId = allEvents.stream()
                .collect(Collectors.groupingBy(AppointmentEvent::getAggregateId));

        return eventsByAggregateId.values().stream()
                .map(this::rebuildAppointmentFromEvents)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public List<AppointmentEvent> getAppointmentHistory(String appointmentId) {
        return eventStore.getEvents(appointmentId);
    }

    private Appointment rebuildAppointmentFromEvents(List<AppointmentEvent> events) {
        if (events.isEmpty())
            return null;

        try {
            Appointment appointment = new Appointment();

            for (AppointmentEvent event : events) {
                Map<String, Object> eventData = objectMapper.readValue(event.getEventData(), Map.class);

                switch (event.getEventType()) {
                    case "APPOINTMENT_SCHEDULED":
                        appointment.setId((String) eventData.get("appointmentId"));
                        appointment.setPatientId(Long.valueOf(eventData.get("patientId").toString()));
                        appointment.setDoctorName((String) eventData.get("doctorName"));
                        appointment.setAppointmentTime(LocalDateTime.parse((String) eventData.get("appointmentTime")));
                        appointment.setReason((String) eventData.get("reason"));
                        appointment.setStatus((String) eventData.get("status"));
                        appointment.setCreatedAt(event.getTimestamp());
                        appointment.setUpdatedAt(event.getTimestamp());
                        break;

                    case "APPOINTMENT_STATUS_UPDATED":
                        appointment.setStatus((String) eventData.get("status"));
                        appointment.setNotes((String) eventData.get("notes"));
                        appointment.setUpdatedAt(event.getTimestamp());
                        break;

                    case "APPOINTMENT_CANCELLED":
                        appointment.setStatus("CANCELLED");
                        appointment.setNotes("Cancelled: " + eventData.get("reason"));
                        appointment.setUpdatedAt(event.getTimestamp());
                        break;
                }
            }

            return appointment;

        } catch (Exception e) {
            throw new RuntimeException("Failed to rebuild appointment from events", e);
        }
    }
}
