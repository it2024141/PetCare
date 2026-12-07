package com.petcare.app.controller;

import com.petcare.app.dto.RegisterRequest;
import com.petcare.app.entity.UserRole;
import com.petcare.app.service.UserService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistrationController {

    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    /* Όταν ο ιδιοκτήτης συμπληρώσει τη φόρμα και πατήσει Register,
    (POST) τα στοιχεία της φόρμας θα σταλούν σε αυτό το endpoint */
    @PostMapping("/signup/owner")
    public String registerOwner(
            @Valid @ModelAttribute("registerRequest") RegisterRequest request,
            BindingResult bindingResult, // κρατάει τα αποτελέσματα των ελέγχων
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "signup-owner"; // αν υπάρχουν λάθη ξαναεμφανίζει τη φόρμα
        }

        try {
            userService.registerUser(request, UserRole.OWNER); // ο Controller αναθέτει την εγγραφή στο Service

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Account created successfully! Please login."
            );

            return "redirect:/login"; // μόλις γίνει επιτυχής εγγραφή τον μεταφέρει στο login page

        } catch (IllegalArgumentException e) {
            model.addAttribute("registrationError", e.getMessage());
            return "signup-owner";
        }
    }

    @PostMapping("/signup/vet")
    public String registerVet(
            @Valid @ModelAttribute("registerRequest") RegisterRequest request,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "signup-vet";
        }

        try {
            userService.registerUser(request, UserRole.VET);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Account created successfully! Please login."
            );

            return "redirect:/login";

        } catch (IllegalArgumentException e) {
            model.addAttribute("registrationError", e.getMessage());
            return "signup-vet";
        }
    }
}
