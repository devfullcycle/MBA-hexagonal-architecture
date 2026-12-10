package br.com.fullcycle.hexagonal.application.domain.person;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmailTest {

    @Test
    @DisplayName("Deve instanciar um e-mail")
    public void testCreate() {

        // given
        final String expectedEmail = "john.doe@gmail.com";

        // when
        final var actualEmail = new Email(expectedEmail);

        // then
        assertEquals(expectedEmail, actualEmail.value());
    }

    @Test
    @DisplayName("Não deve instanciar um e-mail inválido")
    public void testCreateInvalidEmail() {

        // given
        final String expectedMessageException = "Invalid email";
        final String invalidEmail = "john.doe.gmail.com";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> new Email(invalidEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um e-mail nulo")
    public void testCreateNullEmail() {

        // given
        final String expectedMessageException = "Invalid email";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> new Email(null));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }
}