package com.example.springboot_rest_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class RegistrationController {
	
	 @Autowired
	    private RegistrationRepository registrationRepository;

	    @GetMapping("/register")
	    public String showForm(Model model) {
	        model.addAttribute("registration", new Registration());
	        return "form";
	    }

	    @PostMapping("/submit")
	    public String submitForm(@ModelAttribute Registration registration, Model model) {
	        registrationRepository.save(registration);
	        model.addAttribute("message", "Form submitted successfully!");
	        return "form";
	    }

}
