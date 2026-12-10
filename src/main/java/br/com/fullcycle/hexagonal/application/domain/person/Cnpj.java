package br.com.fullcycle.hexagonal.application.domain.person;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;

public record Cnpj(String value) {

    private static final String REGEX_VALIDATION_CNPJ = "^\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}$";

    public Cnpj {
        if (value == null || !value.matches(REGEX_VALIDATION_CNPJ)) {
            throw new ValidationException("Invalid CNPJ");
        }
    }
}
