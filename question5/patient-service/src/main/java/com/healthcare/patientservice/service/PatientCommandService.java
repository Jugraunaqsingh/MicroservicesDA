package com.healthcare.patientservice.service;

import com.healthcare.patientservice.dto.PatientCommand;
import com.healthcare.patientservice.model.Patient;
import com.healthcare.patientservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PatientCommandService {

    @Autowired
    private PatientRepository patientRepository;

    public Patient createPatient(PatientCommand command) {
        if (patientRepository.existsByEmail(command.getEmail())) {
            throw new RuntimeException("Patient with email " + command.getEmail() + " already exists");
        }

        Patient patient = new Patient(
                command.getFirstName(),
                command.getLastName(),
                command.getEmail(),
                command.getPhoneNumber(),
                command.getDateOfBirth());
        patient.setMedicalHistory(command.getMedicalHistory());

        return patientRepository.save(patient);
    }

    public Patient updatePatient(Long id, PatientCommand command) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

        patient.setFirstName(command.getFirstName());
        patient.setLastName(command.getLastName());
        patient.setEmail(command.getEmail());
        patient.setPhoneNumber(command.getPhoneNumber());
        patient.setDateOfBirth(command.getDateOfBirth());
        patient.setMedicalHistory(command.getMedicalHistory());
        patient.setUpdatedAt(LocalDateTime.now());

        return patientRepository.save(patient);
    }

    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Patient not found with id: " + id);
        }
        patientRepository.deleteById(id);
    }
}
