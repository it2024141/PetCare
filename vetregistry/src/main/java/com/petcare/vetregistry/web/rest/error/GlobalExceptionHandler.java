package com.petcare.vetregistry.web.rest.error;

import com.petcare.vetregistry.core.service.exception.LicenseNotFoundException;
import com.petcare.vetregistry.core.service.exception.VerificationConflictException;
import com.petcare.vetregistry.core.service.exception.VerificationRejectedException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.stream.Collectors;

// Μετατρέπει τα exceptions σε HTTP codes
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LicenseNotFoundException.class)
    public ResponseEntity<ApiError> licenseNotFound(LicenseNotFoundException e, HttpServletRequest request) {
        return build(404, "Not Found", e.getMessage(), request);
    }

    @ExceptionHandler(VerificationRejectedException.class)
    public ResponseEntity<ApiError> rejected(VerificationRejectedException e, HttpServletRequest request) {
        return build(422, "Unprocessable Content", e.getMessage(), request);
    }

    @ExceptionHandler(VerificationConflictException.class)
    public ResponseEntity<ApiError> conflict(VerificationConflictException e, HttpServletRequest request) {
        return build(409, "Conflict", e.getMessage(), request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> invalidBody(MethodArgumentNotValidException e, HttpServletRequest request) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return build(400, "Bad Request", message, request);
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ApiError> missingHeader(MissingRequestHeaderException e, HttpServletRequest request) {
        return build(400, "Bad Request", e.getMessage(), request);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> unreadableBody(HttpMessageNotReadableException e, HttpServletRequest request) {
        return build(400, "Bad Request", "Malformed or unreadable request body", request);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> illegalArgument(IllegalArgumentException e, HttpServletRequest request) {
        return build(400, "Bad Request", e.getMessage(), request);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiError> unauthorized(UnauthorizedException e, HttpServletRequest request) {
        ApiError body = new ApiError(Instant.now(), 401, "Unauthorized", e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(401)
                .header(HttpHeaders.WWW_AUTHENTICATE, "Bearer")
                .body(body);
    }
    private ResponseEntity<ApiError> build(int status, String error, String message, HttpServletRequest request) {
        ApiError body = new ApiError(Instant.now(), status, error, message, request.getRequestURI());
        return ResponseEntity.status(status).body(body);
    }
}