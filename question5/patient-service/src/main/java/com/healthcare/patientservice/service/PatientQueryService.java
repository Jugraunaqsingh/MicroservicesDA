package com.healthcare.patientservice.service;

import com.healthcare.patientservice.dto.PatientQuery;
import com.healthcare.patientservice.model.Patient;
import com.healthcare.patientservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PatientQueryService {

    @Autowired
    private PatientRepository patientRepository;

    public List<PatientQuery> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(this::convertToQuery)
                .collect(Collectors.toList());
    }

    public Optional<PatientQuery> getPatientById(Long id) {
        return patientRepository.findById(id)
                .map(this::convertToQuery);
    }

    public Optional<PatientQuery> getPatientByEmail(String email) {
        return patientRepository.findByEmail(email)
                .map(this::convertToQuery);
    }

    private PatientQuery convertToQuery(Patient patient) {
        return new PatientQuery(
                patient.getId(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getEmail(),
                patient.getPhoneNumber(),
                patient.getDateOfBirth(),
                patient.getMedicalHistory(),
                patient.getCreatedAt(),
                patient.getUpdatedAt());
    }
}
