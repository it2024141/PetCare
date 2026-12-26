package com.petcare.app.api;

import com.petcare.app.service.TokenService;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final TokenService service;

    public AuthController(TokenService service) {
        this.service = service;
    }

    public record Login(@Email @NotBlank @Size(max=100) String email,
                        @NotBlank @Size(max=72) String password) {}

    @PostMapping("/login")
    public TokenService.Token login(@Valid @RequestBody Login input) {
        return service.login(input.email(), input.password());
    }

    public record Identity(String email, List<String> roles) {}

    @GetMapping("/me")
    public Identity me(Authentication user) {
        return new Identity(user.getName(), user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority).filter(role -> role.startsWith("ROLE_")).toList());
    }
}
