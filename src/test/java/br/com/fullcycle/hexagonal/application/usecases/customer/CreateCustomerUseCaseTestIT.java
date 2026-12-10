package br.com.fullcycle.hexagonal.application.usecases.customer;

import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.usecases.IntegrationTest;
import br.com.fullcycle.hexagonal.infra.jpa.entities.CustomerEntity;
import br.com.fullcycle.hexagonal.infra.jpa.repositories.CustomerJpaRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CreateCustomerUseCaseTestIT extends IntegrationTest {

    @Autowired
    private CreateCustomerUseCase useCase;

    @Autowired
    private CustomerJpaRepository repository;

    @AfterEach
    public void tearDown() {
        repository.deleteAll();
    }

    @Test
    @DisplayName("Deve criar um cliente")
    public void testCreate() {

        // given
        final String expectedCPF = "123.456.789-01";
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
    public void testCreateWithDuplicatedCPFShouldFail() {

        // given
        final String expectedCPF = "123.456.789-01";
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
        final String expectedCPF = "123.456.789-01";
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
        final CustomerEntity customer = new CustomerEntity(UUID.randomUUID(), name, cpf, email);
        repository.save(customer);
    }
}
