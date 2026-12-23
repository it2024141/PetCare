package com.petcare.vetregistry.core.service.exception;

// Exception όταν η άδεια υπάρχει αλλά δεν γίνεται δεκτή (ανενεργή ή άλλο όνομα) -> 422 HTTP
public class VerificationRejectedException extends RuntimeException {

    public VerificationRejectedException(String message) {
        super(message);
    }
}
