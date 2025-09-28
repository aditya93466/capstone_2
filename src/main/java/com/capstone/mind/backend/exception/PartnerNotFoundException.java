package com.capstone.mind.backend.exception;

public class PartnerNotFoundException extends RuntimeException {
    public PartnerNotFoundException(String message) {
        super(message);
    }

    public PartnerNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public PartnerNotFoundException(Long partnerId) {
        super("Partner not found with ID: " + partnerId);
    }
}
