package com.example.Patient.and.medicine.management2.Repository;

import com.example.Patient.and.medicine.management2.Dto.PatientDto;
import com.example.Patient.and.medicine.management2.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient,Long> {

    Optional<Patient> findByEmail(String email);
}
