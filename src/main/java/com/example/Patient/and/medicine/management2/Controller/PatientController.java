package com.example.Patient.and.medicine.management2.Controller;

import com.example.Patient.and.medicine.management2.Dto.PatientDto;
import com.example.Patient.and.medicine.management2.Service.Imp.PatientServiceImp;
import com.example.Patient.and.medicine.management2.Service.PatientService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
@RequestMapping("/patients")
public class PatientController {
    private PatientService patientService;
    private PatientServiceImp patientServiceImp;

    public PatientController(PatientService patientService,PatientServiceImp patientServiceImp
    ) {
        this.patientService = patientService;
        this.patientServiceImp = patientServiceImp;
    }

    @GetMapping("/home")
    public String displayHome(){
        return "index";
    }
    @GetMapping("/service")
    public String displayServices(){
        return "Services";
    }
    @GetMapping("/hospitalView")
    public String displayHospitalView(){
        return "Hospitalview";
    }
    @GetMapping("/patientHomePage")
    public String displayPatientHomePage(){
        return "patientHomepage";
    }
    @GetMapping("/patientRegistration")
    public String displayPatientRegistrationForm(Model model){
      PatientDto patientDto=new PatientDto();
        model.addAttribute("patient",patientDto);
        return "patientRegistrationForm";
    }
    @PostMapping("/savePatient")
    public String savePatientInTable(@ModelAttribute("patient")PatientDto patientDto, BindingResult result, Model model){
        Optional<PatientDto> existingPatientOpt = Optional.ofNullable(patientServiceImp.findByEmail(patientDto.getEmail()));
        if (existingPatientOpt.isPresent()) {
            result.rejectValue("email", "email.exist", "This email already exists");
        }

        if(result.hasErrors()) {
            model.addAttribute("patient", patientDto);
            return "patientRegistrationForm";
        }
        patientService.savePatient(patientDto);
        return "redirect:/patients/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/loginWithEmailAndPassword")
    public String login(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model,
            HttpSession session) {
        if (patientServiceImp.authenticate(email, password)) {
            session.setAttribute("loggedInUser", email);
            return "redirect:/patients/patientHomePage"; // Redirect to homepage after login
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login"; // Show login page again with an error message
        }
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Destroy session
        return "index.html";
    }
}
