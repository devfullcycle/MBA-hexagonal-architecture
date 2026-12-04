package br.com.fullcycle.hexagonal.application.usecases;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.models.Customer;
import br.com.fullcycle.hexagonal.repositories.CustomerRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

public class CreateCustomerUseCaseTestIT extends IntegrationTest {

    @Autowired
    private CreateCustomerUseCase useCase;

    @Autowired
    private CustomerRepository repository;

    @AfterEach
    public void tearDown() {
        repository.deleteAll();
    }

    @Test
    @DisplayName("Deve criar um cliente")
    public void testCreate() {

        // given
        final String expectedCPF = "12345678901";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final var createInput = new CreateCustomerUseCase.Input(expectedCPF, expectedEmail, expectedName);

        // when
        final CreateCustomerUseCase.Output output = useCase.execute(createInput);

        // then
        assertNotNull(output.id());
        assertEquals(expectedCPF, output.cpf());
        assertEquals(expectedEmail, output.email());
        assertEquals(expectedName, output.name());
    }

    @Test
    @DisplayName("Não dece cadastrar um cliente com CPF duplicado")
    public void testCreateWithDuplicatedCPFShouldFail() throws Exception {

        // given
        final String expectedCPF = "12345678901";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final var createInput = new CreateCustomerUseCase.Input(expectedCPF, expectedEmail, expectedName);

        // when
        createCustomer(expectedCPF, expectedEmail, expectedName);

        // then
        assertThrows(ValidationException.class, () -> useCase.execute(createInput));
    }

    @Test
    @DisplayName("Não dece cadastrar um cliente com email duplicado")
    public void testCreateWithDuplicatedEmailShouldFail() {

        // given
        final String expectedCPF = "12345678901";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final var createInput = new CreateCustomerUseCase.Input(
                expectedCPF, expectedEmail, expectedName);

        // when
        createCustomer(expectedCPF, expectedEmail, expectedName);

        // then
        assertThrows(ValidationException.class, () -> useCase.execute(createInput));
    }

    private void createCustomer(String cpf, String email, String name) {
        final Customer customer = new Customer(null, name, cpf, email);
        repository.save(customer);
    }
}
