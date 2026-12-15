package com.petcare.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/owner/home")
    public String ownerHome() {
        return "owner/home";
    }

    @GetMapping("/vet/home")
    public String vetHome() {
        return "vet/home";
    }
}