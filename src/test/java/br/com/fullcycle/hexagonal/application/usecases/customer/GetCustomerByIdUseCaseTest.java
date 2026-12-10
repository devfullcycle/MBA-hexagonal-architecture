package br.com.fullcycle.hexagonal.application.usecases.customer;

import br.com.fullcycle.hexagonal.application.domain.customer.Customer;
import br.com.fullcycle.hexagonal.application.repository.InMemoryCustomerRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class GetCustomerByIdUseCaseTest {

    @Test
    @DisplayName("Deve obter customer pelo id")
    public void testGetCustomerById() {

        // given
        final String expectedCPF = "123.456.789-01";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final var aCustomer = Customer.newCustomer(expectedName, expectedCPF, expectedEmail);

        final String expectedId = aCustomer.getId().value();

        final var input = new GetCustomerByIdUseCase.Input(expectedId);

        // when
        final var customerRepository = new InMemoryCustomerRepository();
        customerRepository.create(aCustomer);
        final var useCase = new GetCustomerByIdUseCase(customerRepository);
        final GetCustomerByIdUseCase.Output output = useCase.execute(input).get();

        // then
        assertEquals(expectedId, output.id());
        assertEquals(expectedCPF, output.cpf());
        assertEquals(expectedEmail, output.email());
        assertEquals(expectedName, output.name());
    }

    @Test
    @DisplayName("Deve obter vazio ao tentar recuperar um cliente não existente por id")
    public void testGetCustomerByIdWithInvalidId() {

        // given
        final String expectedId = UUID.randomUUID().toString();

        final var input = new GetCustomerByIdUseCase.Input(expectedId);

        // when
        final var customerRepository = new InMemoryCustomerRepository();

        final var useCase = new GetCustomerByIdUseCase(customerRepository);
        final Optional<GetCustomerByIdUseCase.Output> output = useCase.execute(input);

        // then
        assertTrue(output.isEmpty());
    }
}