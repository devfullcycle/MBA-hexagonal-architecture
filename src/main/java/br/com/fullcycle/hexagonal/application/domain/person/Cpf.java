package br.com.fullcycle.hexagonal.application.domain.person;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;

public record Cpf(String value) {

    private static final String REGEX_VALIDATION_CPF = "^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$";

    public Cpf {
        if (value == null || !value.matches(REGEX_VALIDATION_CPF)) {
            throw new ValidationException("Invalid CPF");
        }
    }
}
