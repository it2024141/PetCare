package com.petcare.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DocsController {
    @GetMapping({"/swagger-ui", "/swagger-ui/", "/swagger-ui/index.html"})
    public String docs() {
        return "swagger";
    }
}
