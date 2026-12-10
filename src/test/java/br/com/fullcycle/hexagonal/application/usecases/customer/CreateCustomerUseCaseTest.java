package br.com.fullcycle.hexagonal.application.usecases.customer;

import br.com.fullcycle.hexagonal.application.domain.customer.Customer;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.repositories.CustomerRepository;
import br.com.fullcycle.hexagonal.application.repository.InMemoryCustomerRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CreateCustomerUseCaseTest {

    @Test
    @DisplayName("Deve criar um cliente")
    public void testCreate() {

        // given
        final String expectedCPF = "123.456.789-01";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final var createInput = new CreateCustomerUseCase.Input(expectedCPF, expectedEmail, expectedName);

        // when
        CustomerRepository customerRepository = new InMemoryCustomerRepository();

        final CreateCustomerUseCase useCase = new CreateCustomerUseCase(customerRepository);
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
        final var aCustomer = Customer.newCustomer(expectedName, expectedCPF, expectedEmail);

        // when
        CustomerRepository customerRepository = new InMemoryCustomerRepository();
        customerRepository.create(aCustomer);

        final CreateCustomerUseCase useCase = new CreateCustomerUseCase(customerRepository);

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

        final var aCustomer = Customer.newCustomer(expectedName, expectedCPF, expectedEmail);
        final var createInput = new CreateCustomerUseCase.Input("987.654.321-01", expectedEmail, expectedName);

        // when
        CustomerRepository customerRepository = new InMemoryCustomerRepository();
        customerRepository.create(aCustomer);

        final CreateCustomerUseCase useCase = new CreateCustomerUseCase(customerRepository);

        // then
        assertThrows(ValidationException.class, () -> useCase.execute(createInput));
    }
}
