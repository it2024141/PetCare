package com.petcare.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import com.petcare.app.dto.RegisterRequest;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/logout")
    public String confirmLogout() {
        return "logout";
    }

    @GetMapping("/signup")
    public String signup() {
        return "signup";
    }

    @GetMapping("/signup/owner")
    public String signupOwner(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "signup-owner";
    }

    @GetMapping("/signup/vet")
    public String signupVet(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "signup-vet";
    }
}

