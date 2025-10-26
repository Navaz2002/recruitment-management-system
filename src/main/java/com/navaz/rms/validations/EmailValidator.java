package com.navaz.rms.validations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmailValidator implements ConstraintValidator<ValidEmail, String> {
    @Override
    public boolean isValid(String email, ConstraintValidatorContext constraintValidatorContext) {

        if (email.contains("..")) return false;


        String[] parts = email.split("@");
        if (parts.length != 2) return false;

        String local = parts[0];
        String domain = parts[1];


        if (local.length() > 64) return false;


        if (local.startsWith(".") || local.endsWith(".")) return false;


        String[] labels = domain.split("\\.");
        for (String label : labels) {
            if (label.isEmpty()) return false;
            if (label.length() > 63) return false;
            if (label.startsWith("-") || label.endsWith("-")) return false;
        }

        return true;

    }
}
