package br.com.fullcycle.hexagonal.application.domain.person;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CpfTest {

    @Test
    @DisplayName("Deve instanciar um CPF")
    public void testCreate() {

        // given
        final String expectedCPF = "123.456.789-01";

        // when
        final var actualCpf = new Cpf(expectedCPF);

        // then
        assertEquals(expectedCPF, actualCpf.value());
    }

    @Test
    @DisplayName("Não deve instanciar um CPF inválido")
    public void testCreateInvalidCPF() {

        // given
        final String expectedMessageException = "Invalid CPF";
        final String invalidCpf = "12345678901";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> new Cpf(invalidCpf));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um CPF nulo")
    public void testCreateNullCPF() {

        // given
        final String expectedMessageException = "Invalid CPF";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> new Cpf(null));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }
}