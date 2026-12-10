package br.com.fullcycle.hexagonal.application.domain.customer;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    @DisplayName("Deve instanciar um cliente")
    public void testCreate() {

        // given
        final String expectedCPF = "123.456.789-01";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        // when

        final var actualCustomer = Customer.newCustomer(expectedName, expectedCPF, expectedEmail);

        // then
        assertNotNull(actualCustomer.getId().value());
        assertEquals(expectedCPF, actualCustomer.getDocument().value());
        assertEquals(expectedEmail, actualCustomer.getEmail().value());
        assertEquals(expectedName, actualCustomer.getName().value());
    }


    @Test
    @DisplayName("Não deve instanciar um cliente com CPF inválido")
    public void testCreateInvalidCPF() {

        // given
        final String expectedMessageException = "Invalid CPF";

        final String invalidCpf = "12345678901";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Customer.newCustomer(expectedName, invalidCpf, expectedEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um cliente com CPF nulo")
    public void testCreateNullCPF() {

        // given
        final String expectedMessageException = "Invalid CPF";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Customer.newCustomer(expectedName, null, expectedEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um cliente com e-mail inválido")
    public void testCreateInvalidEmail() {

        // given
        final String expectedMessageException = "Invalid email";
        final String expectedCPF = "123.456.789-01";
        final String invalidEmail = "john.doe.gmail.com";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Customer.newCustomer(expectedName, expectedCPF, invalidEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um cliente com e-mail nulo")
    public void testCreateNullEmail() {

        // given
        final String expectedMessageException = "Invalid email";
        final String expectedCPF = "123.456.789-01";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Customer.newCustomer(expectedName, expectedCPF, null));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um cliente com nome nulo")
    public void testCreateNullName() {

        // given
        final String expectedMessageException = "Name cannot be null";
        final String expectedCPF = "123.456.789-01";
        final String expectedEmail = "john.doe@gmail.com";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Customer.newCustomer(null, expectedCPF, expectedEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }
}
