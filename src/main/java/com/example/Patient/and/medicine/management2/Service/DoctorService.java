package com.example.Patient.and.medicine.management2.Service;

import com.example.Patient.and.medicine.management2.Entity.Doctor;
import com.example.Patient.and.medicine.management2.Repository.DoctorRepository;

import com.example.Patient.and.medicine.management2.exception.EmailAlreadyExisting;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class  DoctorService {

    @Autowired
    private final DoctorRepository doctorRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); // Use bcrypt

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }


    // Save Doctor with encrypted password

    public Doctor saveDoctor(Doctor doctor) {
        doctor.setPassword(passwordEncoder.encode(doctor.getPassword())); // Encrypt password before saving
        return doctorRepository.save(doctor);
    }

    // Find Doctor by Email

    public Doctor findByEmail(String email) {
        Optional<Doctor> optionalDoctorEmail=doctorRepository.findByEmail(email);
        return optionalDoctorEmail.orElse(null);
    }
    

    // Authenticate Doctor (compare raw password with encrypted password)

    public boolean authenticate(String email, String rawPassword) {
        Doctor doctor = findByEmail(email);
        return (doctor != null && passwordEncoder.matches(rawPassword, doctor.getPassword()));
    }



    public Doctor registerDoctor(Doctor doctor) {
        if (doctorRepository.findByEmail(doctor.getEmail()).isPresent()) {
            throw new EmailAlreadyExisting("Email " + doctor.getEmail() + " is already in use");
        }
        doctor.setPassword(passwordEncoder.encode(doctor.getPassword())); // Encrypt password before saving
        return doctorRepository.save(doctor);
    }

}
