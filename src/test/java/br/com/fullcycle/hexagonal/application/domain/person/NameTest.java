package br.com.fullcycle.hexagonal.application.domain.person;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NameTest {

    @Test
    @DisplayName("Deve instanciar um nome")
    public void testCreate() {

        // given
        final String expectedName = "John Doe";

        // when
        final var actualName = new Name(expectedName);

        // then
        assertEquals(expectedName, actualName.value());
    }

    @Test
    @DisplayName("Não deve instanciar um nome nulo")
    public void testCreateNullName() {

        // given
        final String expectedMessageException = "Name cannot be null";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> new Name(null));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }
}