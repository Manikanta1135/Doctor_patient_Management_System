package com.example.Patient.and.medicine.management2.Controller;


import com.example.Patient.and.medicine.management2.Entity.Appointment;
import com.example.Patient.and.medicine.management2.Service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    public String showTimeSlots() {
        return "timeslot";  // Make sure timeslot.html is in templates
    }

    @GetMapping("/form")
    public String showAppointmentForm(@RequestParam String date, @RequestParam String time, Model model) {
        model.addAttribute("selectedDate", date);
        model.addAttribute("selectedTime", time);
        return "appointment"; // Ensure appointment.html is inside templates
    }

    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute Appointment appointment, RedirectAttributes redirectAttributes) {
         appointmentService.saveAppointment(appointment);
        // Add success message
        redirectAttributes.addFlashAttribute("successMessage", "Appointment booked successfully!");

        return "patientHomePage";  // Redirect to patient home page
    }

    @GetMapping("/viewHistory")
    public String getAllAppointments(Model model){
        List<Appointment> appointmentList= appointmentService.getAllAppointments();
//        model.addAttribute("viewAppointments",appointmentList);
        if (appointmentList.isEmpty()) {
            model.addAttribute("message", "No Appointments found.");
        } else {
            model.addAttribute("viewAppointments", appointmentList);
        }
        return "appointmentHistory";
    }
    @GetMapping("/viewHistoryDoc")
    public String getDoctorAppointments(Model model){
        List<Appointment> appointmentList= appointmentService.getAllAppointments();
        model.addAttribute("viewAppointments",appointmentList);
        return "DoctorAppointmentHistory";
    }



}
