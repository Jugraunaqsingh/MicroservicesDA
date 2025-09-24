package com.healthcare.patientservice.controller;

import com.healthcare.patientservice.dto.PatientCommand;
import com.healthcare.patientservice.dto.PatientQuery;
import com.healthcare.patientservice.model.Patient;
import com.healthcare.patientservice.service.PatientCommandService;
import com.healthcare.patientservice.service.PatientQueryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    @Autowired
    private PatientCommandService commandService;

    @Autowired
    private PatientQueryService queryService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createPatient(@RequestBody PatientCommand command) {
        try {
            Patient patient = commandService.createPatient(command);
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Patient created successfully",
                    "data", patient,
                    "timestamp", System.currentTimeMillis()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", e.getMessage(),
                    "timestamp", System.currentTimeMillis()));
        }
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllPatients() {
        List<PatientQuery> patients = queryService.getAllPatients();
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "data", patients,
                "count", patients.size(),
                "timestamp", System.currentTimeMillis()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getPatientById(@PathVariable Long id) {
        return queryService.getPatientById(id)
                .map(patient -> ResponseEntity.ok(Map.of(
                        "status", "success",
                        "data", patient,
                        "timestamp", System.currentTimeMillis())))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updatePatient(@PathVariable Long id,
            @RequestBody PatientCommand command) {
        try {
            Patient patient = commandService.updatePatient(id, command);
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Patient updated successfully",
                    "data", patient,
                    "timestamp", System.currentTimeMillis()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", e.getMessage(),
                    "timestamp", System.currentTimeMillis()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletePatient(@PathVariable Long id) {
        try {
            commandService.deletePatient(id);
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Patient deleted successfully",
                    "timestamp", System.currentTimeMillis()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", e.getMessage(),
                    "timestamp", System.currentTimeMillis()));
        }
    }
}
