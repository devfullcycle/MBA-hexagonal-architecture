package br.com.fullcycle.hexagonal.application.domain.person;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CnpjTest {

    @Test
    @DisplayName("Deve instanciar um CNPJ")
    public void testCreate() {

        // given
        final String expectedCNPJ = "12.345.678/0001-90";

        // when
        final var actualCnpj = new Cnpj(expectedCNPJ);

        // then
        assertEquals(expectedCNPJ, actualCnpj.value());
    }

    @Test
    @DisplayName("Não deve instanciar um CNPJ inválido")
    public void testCreateInvalidCNPJ() {

        // given
        final String expectedMessageException = "Invalid CNPJ";
        final String invalidCNPJ = "12345678000190";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> new Cnpj(invalidCNPJ));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um CNPJ nulo")
    public void testCreateNullCNPJ() {

        // given
        final String expectedMessageException = "Invalid CNPJ";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> new Cnpj(null));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }
}