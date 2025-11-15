package com.example.Patient.and.medicine.management2.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary Key ✅

    private String appointmentId;
    private String patientName;

    @Lob // Large text storage for prescription
    private String medicineData;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getMedicineData() {
        return medicineData;
    }

    public void setMedicineData(String medicineData) {
        this.medicineData = medicineData;
    }
}
