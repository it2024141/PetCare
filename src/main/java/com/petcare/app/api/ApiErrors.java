package com.petcare.app.api;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice(basePackageClasses = AuthController.class)
public class ApiErrors {
    public record Error(int status, String message) {}

    @ExceptionHandler(AuthenticationException.class)
    ResponseEntity<Error> login() {
        return ResponseEntity.status(401).body(new Error(401, "Incorrect email or password"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<Error> invalid(MethodArgumentNotValidException ex) {
        var field = ex.getBindingResult().getFieldError();
        String message = field == null ? "Invalid input" : field.getField() + ": " + field.getDefaultMessage();
        return ResponseEntity.badRequest().body(new Error(400, message));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<Error> malformed() {
        return ResponseEntity.badRequest().body(new Error(400, "Invalid JSON"));
    }
}
