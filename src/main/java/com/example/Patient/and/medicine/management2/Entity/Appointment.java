package com.example.Patient.and.medicine.management2.Entity;
import jakarta.persistence.*;
@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String appointmentId;
    private String selectedDate;
    private String selectedTime;
    private String patientName;
    private String gender;
    private String doctor;
    private int age;

    public Appointment() {
    }

    public Appointment(Long id, String appointmentId, String selectedDate, String selectedTime, String patientName, String gender, String doctor, int age) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.selectedDate = selectedDate;
        this.selectedTime = selectedTime;
        this.patientName = patientName;
        this.gender = gender;
        this.doctor = doctor;
        this.age = age;
    }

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

    public String getSelectedDate() {
        return selectedDate;
    }

    public void setSelectedDate(String selectedDate) {
        this.selectedDate = selectedDate;
    }

    public String getSelectedTime() {
        return selectedTime;
    }

    public void setSelectedTime(String selectedTime) {
        this.selectedTime = selectedTime;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
