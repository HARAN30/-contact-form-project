package com.example.contactform.controller;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin

public class ContactController {

    @PostMapping("/contact")
    public String submitForm(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String message) {

        // Print data in console
        System.out.println("Form Submitted Successfully!");
        System.out.println("Name : " + name);
        System.out.println("Email : " + email);
        System.out.println("Message : " + message);

        return "Form submitted successfully!";
    }
}
