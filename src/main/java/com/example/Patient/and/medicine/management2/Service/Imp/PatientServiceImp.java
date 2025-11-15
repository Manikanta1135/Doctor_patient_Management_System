package com.example.Patient.and.medicine.management2.Service.Imp;

import com.example.Patient.and.medicine.management2.Dto.PatientDto;
import com.example.Patient.and.medicine.management2.Entity.Patient;
import com.example.Patient.and.medicine.management2.Repository.PatientRepository;
import com.example.Patient.and.medicine.management2.Service.PatientService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PatientServiceImp implements PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); // Use bcrypt

    public PatientServiceImp(PatientRepository patientRepository, ModelMapper modelMapper) {
        this.patientRepository = patientRepository;
        this.modelMapper = modelMapper;
    }

    public PatientDto savePatient(PatientDto patientDto) {
        Patient patient = modelMapper.map(patientDto, Patient.class);

        // Encrypt the password before saving
        patient.setPassword(passwordEncoder.encode(patientDto.getPassword()));

        Patient savedPatient = patientRepository.save(patient);
        return modelMapper.map(savedPatient, PatientDto.class);
    }

    @Override
    public PatientDto findByEmail(String email) {
        Optional<Patient> patientOptional = patientRepository.findByEmail(email);
        return patientOptional.map(patient -> modelMapper.map(patient, PatientDto.class)).orElse(null);
    }

//    @Override
//    public PatientDto findByEmail(String email) {
//        Patient patient = patientRepository.findByEmail(email)
//                .orElseThrow(() -> new EntityNotFoundException("Patient with email " + email + " not found"));
//
//        return modelMapper.map(patient, PatientDto.class);
//    }


    @Override
    public Patient getPatientById(Long patientId) {
        Optional<Patient> existingId=patientRepository.findById(patientId);
        return modelMapper.map(existingId,Patient.class);

    }

    public boolean authenticate(String email, String rawPassword) {
        PatientDto patientDto = findByEmail(email);
        return (patientDto != null && passwordEncoder.matches(rawPassword, patientDto.getPassword()));
    }

}


//package com.example.Patient.and.medicine.management2.Service.Imp;
//
//import com.example.Patient.and.medicine.management2.Dto.PatientDto;
//import com.example.Patient.and.medicine.management2.Entity.Patient;
//import com.example.Patient.and.medicine.management2.Repository.PatientRepository;
//import com.example.Patient.and.medicine.management2.Service.PatientService;
//import com.example.Patient.and.medicine.management2.exception.EmailAlreadyExisting;
//import jakarta.persistence.EntityNotFoundException;
//import org.modelmapper.ModelMapper;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class PatientServiceImp implements PatientService {
//
//    private final PatientRepository patientRepository;
//    private final ModelMapper modelMapper;
//    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); // Use bcrypt
//
//    public PatientServiceImp(PatientRepository patientRepository, ModelMapper modelMapper) {
//        this.patientRepository = patientRepository;
//        this.modelMapper = modelMapper;
//    }
//
//    // ✅ Save Patient with Email Uniqueness Check
//    public PatientDto savePatient(PatientDto patientDto) {
//        // Check if email already exists
//        if (patientRepository.findByEmail(patientDto.getEmail()).isPresent()) {
//            throw new EmailAlreadyExisting("Email " + patientDto.getEmail() + " is already in use.");
//        }
//
//        Patient patient = modelMapper.map(patientDto, Patient.class);
//        patient.setPassword(passwordEncoder.encode(patientDto.getPassword())); // Encrypt password before saving
//
//        Patient savedPatient = patientRepository.save(patient);
//        return modelMapper.map(savedPatient, PatientDto.class);
//    }
//
//    // ✅ Find Patient by Email (Throws Exception if Not Found)
//    @Override
//    public PatientDto findByEmail(String email) {
//        Patient patient = patientRepository.findByEmail(email)
//                .orElseThrow(() -> new EntityNotFoundException("Patient with email " + email + " not found"));
//
//        return modelMapper.map(patient, PatientDto.class);
//    }
//
//    // ✅ Find Patient by ID with Proper Exception Handling
//    @Override
//    public Patient getPatientById(Long patientId) {
//        return  patientRepository.findById(patientId)
//                .orElseThrow(() -> new EntityNotFoundException("Patient with ID " + patientId + " not found"));
//
//
//    }
//
//    // ✅ Authenticate Patient with Exception Handling
//    public boolean authenticate(String email, String rawPassword) {
//        Patient patient = patientRepository.findByEmail(email)
//                .orElseThrow(() -> new EntityNotFoundException("Invalid email or password."));
//
//        if (!passwordEncoder.matches(rawPassword, patient.getPassword())) {
//            throw new IllegalArgumentException("Invalid email or password.");
//        }
//        return true;
//    }
//}
