package com.example.Patient.and.medicine.management2.Service;

import com.example.Patient.and.medicine.management2.Entity.Medicine;
import com.example.Patient.and.medicine.management2.Repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MedicineService {
    @Autowired
    private MedicineRepository medicineRepository;

    public void saveMedicine(Medicine medicine) {
        medicineRepository.save(medicine);
    }
    public List<Medicine> getAllMedicines() {
        List<Medicine> medicines = medicineRepository.findAll();
        return (medicines != null) ? medicines : Collections.emptyList();
    }

}

