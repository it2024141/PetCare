package com.petcare.app.port;

public class VetVerificationRejectedException extends RuntimeException {

    public enum Reason {
        LICENSE_NOT_FOUND,   // 404
        LICENSE_REJECTED,    // 422: ανενεργή άδεια ή στοιχεία που δεν ταιριάζουν
        CONFLICT             // 409: η άδεια έχει ήδη επαληθευτεί
    }

    private final Reason reason;

    public VetVerificationRejectedException(Reason reason, String message) {
        super(message);
        this.reason = reason;
    }

    public Reason getReason() {
        return reason;
    }
}
