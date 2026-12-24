package com.petcare.app.port;

import java.util.Optional;

public interface VetRegistryPort {

    /**
     * Ανάκτηση μιας άδειας από το μητρώο.
     * Επιστρέφει empty αν η άδεια δεν υπάρχει (επιχειρησιακό αποτέλεσμα).
     * Πετά VetRegistryUnavailableException σε τεχνική αποτυχία (timeout, 5xx, κλειστή υπηρεσία).
     */
    Optional<RegistryLicense> findLicense(String licenseNumber);

    /**
     * Καταγραφή επαλήθευσης. Το idempotencyKey πρέπει να είναι το ίδιο σε επαναλήψεις της ίδιας προσπάθειας.
     * Πετά VetVerificationRejectedException για επιχειρησιακή απόρριψη
     * και VetRegistryUnavailableException για τεχνική αποτυχία.
     */
    RegistryVerification verify(String idempotencyKey, String licenseNumber,
                                String firstName, String lastName);
}
