package br.com.fullcycle.hexagonal.application.domain.partner;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PartnerTest {

    @Test
    @DisplayName("Deve instanciar um parceiro")
    public void testCreate() {

        // given
        final String expectedCNPJ = "12.345.678/0001-90";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        // when
        final var actualPartner = Partner.newPartner(expectedName, expectedCNPJ, expectedEmail);

        // then
        assertNotNull(actualPartner.getId().value());
        assertEquals(expectedCNPJ, actualPartner.getDocument().value());
        assertEquals(expectedEmail, actualPartner.getEmail().value());
        assertEquals(expectedName, actualPartner.getName().value());
    }

    @Test
    @DisplayName("Não deve instanciar um parceiro com CNPJ inválido")
    public void testCreateInvalidCNPJ() {

        // given
        final String expectedMessageException = "Invalid CNPJ";
        final String invalidCNPJ = "12345678000190";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Partner.newPartner(expectedName, invalidCNPJ, expectedEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um parceiro com CNPJ nulo")
    public void testCreateNullCNPJ() {

        // given
        final String expectedMessageException = "Invalid CNPJ";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Partner.newPartner(expectedName, null, expectedEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um parceiro com e-mail inválido")
    public void testCreateInvalidEmail() {

        // given
        final String expectedMessageException = "Invalid email";
        final String expectedCNPJ = "12.345.678/0001-90";
        final String invalidEmail = "john.doe.gmail.com";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Partner.newPartner(expectedName, expectedCNPJ, invalidEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um parceiro com e-mail nulo")
    public void testCreateNullEmail() {

        // given
        final String expectedMessageException = "Invalid email";
        final String expectedCNPJ = "12.345.678/0001-90";
        final String expectedName = "John Doe";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Partner.newPartner(expectedName, expectedCNPJ, null));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve instanciar um parceiro com nome nulo")
    public void testCreateNullName() {

        // given
        final String expectedMessageException = "Name cannot be null";
        final String expectedCNPJ = "12.345.678/0001-90";
        final String expectedEmail = "john.doe@gmail.com";

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Partner.newPartner(null, expectedCNPJ, expectedEmail));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }
}