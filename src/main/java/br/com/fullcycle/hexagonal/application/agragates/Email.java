package br.com.fullcycle.hexagonal.application.agragates;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;

public record Email(String value) {

    private static final String REGEX_VALIDATION_EMAIL = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";

    public Email {
        if (value == null || !value.matches(REGEX_VALIDATION_EMAIL)) {
            throw new ValidationException("Invalid email");
        }
    }
}
