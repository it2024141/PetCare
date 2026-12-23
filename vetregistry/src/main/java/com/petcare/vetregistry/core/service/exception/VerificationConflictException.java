package com.petcare.vetregistry.core.service.exception;

// Exception όταν το αίτημα συγκρούεται με κάτι που ήδη έγινε
// (το ίδιο key με άλλο περιεχόμενο, ή η άδεια έχει ήδη επαληθευτεί) -> 409 ΗΤΤΠ
public class VerificationConflictException extends RuntimeException {

    public VerificationConflictException(String message) {
        super(message);
    }
}
