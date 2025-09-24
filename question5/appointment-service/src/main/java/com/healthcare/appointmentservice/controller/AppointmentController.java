package com.healthcare.appointmentservice.controller;

import com.healthcare.appointmentservice.dto.AppointmentCommand;
import com.healthcare.appointmentservice.model.Appointment;
import com.healthcare.appointmentservice.model.AppointmentEvent;
import com.healthcare.appointmentservice.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> scheduleAppointment(@RequestBody AppointmentCommand command) {
        try {
            String appointmentId = appointmentService.scheduleAppointment(command);
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Appointment scheduled successfully",
                    "appointmentId", appointmentId,
                    "timestamp", System.currentTimeMillis()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", e.getMessage(),
                    "timestamp", System.currentTimeMillis()));
        }
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAppointments() {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "data", appointments,
                "count", appointments.size(),
                "timestamp", System.currentTimeMillis()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAppointment(@PathVariable String id) {
        return appointmentService.getAppointment(id)
                .map(appointment -> ResponseEntity.ok(Map.of(
                        "status", "success",
                        "data", appointment,
                        "timestamp", System.currentTimeMillis())))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateAppointmentStatus(
            @PathVariable String id,
            @RequestBody Map<String, String> request) {
        try {
            String status = request.get("status");
            String notes = request.get("notes");
            appointmentService.updateAppointmentStatus(id, status, notes);
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Appointment status updated successfully",
                    "timestamp", System.currentTimeMillis()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", e.getMessage(),
                    "timestamp", System.currentTimeMillis()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> cancelAppointment(
            @PathVariable String id,
            @RequestBody(required = false) Map<String, String> request) {
        try {
            String reason = request != null ? request.get("reason") : "No reason provided";
            appointmentService.cancelAppointment(id, reason);
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Appointment cancelled successfully",
                    "timestamp", System.currentTimeMillis()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", e.getMessage(),
                    "timestamp", System.currentTimeMillis()));
        }
    }

    @GetMapping("/{id}/history")
    public ResponseEntity<Map<String, Object>> getAppointmentHistory(@PathVariable String id) {
        List<AppointmentEvent> history = appointmentService.getAppointmentHistory(id);
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "data", history,
                "count", history.size(),
                "timestamp", System.currentTimeMillis()));
    }
}
