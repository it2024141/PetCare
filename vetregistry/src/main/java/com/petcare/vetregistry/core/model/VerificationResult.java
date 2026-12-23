package com.petcare.vetregistry.core.model;

// Επιστρέφει true or false για το αν δημιουργήθηκε τώρα ή επαναλήφθηκε από παλιότερη φορά
public record VerificationResult(Verification verification, boolean created) {
}
