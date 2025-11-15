package com.example.Patient.and.medicine.management2.Controller;
import com.example.Patient.and.medicine.management2.Entity.Medicine;
import com.example.Patient.and.medicine.management2.Service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@Controller
public class MedicineController {
    @Autowired
    private MedicineService medicineService;

    @GetMapping("/medicines/add")
    public String showAddMedicineForm(@RequestParam String appointmentId,
                                      @RequestParam String patientName,
                                      Model model) {
        model.addAttribute("appointmentId", appointmentId);
        model.addAttribute("patientName", patientName);
        model.addAttribute("medicine", new Medicine()); // Ensure medicine object exists

        return "add-medicine"; // This should match the Thymeleaf template name (add-medicine.html)
    }
    @PostMapping("/medicines/add")
    public String addMedicine(@ModelAttribute Medicine medicine,
                              @RequestParam("appointmentId") String appointmentId,
                              @RequestParam("patientName") String patientName) {
        medicine.setAppointmentId(appointmentId);
        medicine.setPatientName(patientName);

        medicineService.saveMedicine(medicine);

        return "redirect:/appointments/viewHistoryDoc"; // Redirect back to appointments list
    }

    @GetMapping("/viewAllMedicines")
    public String getAllMedicines(Model model) {
        List<Medicine> medicineList = medicineService.getAllMedicines();

        if (medicineList.isEmpty()) {
            model.addAttribute("message", "No medicines found.");
        } else {
            model.addAttribute("medicines", medicineList);
        }

        return "PatientViewMedicine";
    }



}
