package com.pm.patientservice.exception;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class EmailAlreadyExists extends RuntimeException {
    public EmailAlreadyExists( String s) {
        super(s);
    }
}
