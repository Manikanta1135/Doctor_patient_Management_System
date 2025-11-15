package com.example.Patient.and.medicine.management2.Service;

import com.example.Patient.and.medicine.management2.Dto.PatientDto;
import com.example.Patient.and.medicine.management2.Entity.Patient;
import org.springframework.stereotype.Service;

import java.util.Optional;


public interface PatientService {
    PatientDto savePatient(PatientDto patientDto);
    PatientDto findByEmail(String email);
    Patient  getPatientById(Long patientId);
}
