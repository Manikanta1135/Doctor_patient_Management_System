package com.example.Patient.and.medicine.management2.Controller;


import com.example.Patient.and.medicine.management2.Entity.Appointment;
import com.example.Patient.and.medicine.management2.Entity.Doctor;
import com.example.Patient.and.medicine.management2.Service.DoctorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;
    private Appointment appointment;
    @GetMapping("/doctorHomePage")
    public String DisplayDoctorHomePage(){
        return "DoctorHomePage";
    }
    @GetMapping("/register")
    public String DisplayRegistrationForm(Model model){
        Doctor doctor=new Doctor();
        model.addAttribute("doctor",doctor);
        return "DoctorRegistration";
    }
    @PostMapping("/saveDoctor")
    public String saveDoctor(@ModelAttribute("doctor") Doctor doctor, Model model, BindingResult result){
        Optional<Doctor> existingDoctorEmail=Optional.ofNullable(doctorService.findByEmail(doctor.getEmail()));
        if(existingDoctorEmail.isPresent()){
            result.rejectValue("email", "email.exist", "This email already exists");
        }
        if(result.hasErrors()) {
            model.addAttribute("doctor", doctor);
            return "DoctorRegistration";
        }
        doctorService.saveDoctor(doctor);
        return "redirect:/doctors/login";
    }
    @GetMapping("/login")
    public String showLoginPage() {
        return "DoctorLogin";
    }

    @PostMapping("/loginWithEmailAndPassword")
    public String login(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model,
            HttpSession session) {

        if (doctorService.authenticate(email, password)) {
            session.setAttribute("loggedInUser", email);
            return "redirect:/doctors/doctorHomePage"; // Redirect to homepage after login
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "DoctorLogin"; // Show login page again with an error message
        }
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Destroy session
        return "index";
    }
}
