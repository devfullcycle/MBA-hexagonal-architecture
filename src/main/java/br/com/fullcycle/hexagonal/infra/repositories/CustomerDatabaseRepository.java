package br.com.fullcycle.hexagonal.infra.repositories;

import br.com.fullcycle.hexagonal.application.domain.customer.Customer;
import br.com.fullcycle.hexagonal.application.domain.customer.CustomerId;
import br.com.fullcycle.hexagonal.application.domain.person.Cpf;
import br.com.fullcycle.hexagonal.application.domain.person.Email;
import br.com.fullcycle.hexagonal.application.repositories.CustomerRepository;
import br.com.fullcycle.hexagonal.infra.jpa.entities.CustomerEntity;
import br.com.fullcycle.hexagonal.infra.jpa.repositories.CustomerJpaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Component
public class CustomerDatabaseRepository implements CustomerRepository {

    private final CustomerJpaRepository customerJpaRepository;

    public CustomerDatabaseRepository(CustomerJpaRepository customerJpaRepository) {
        this.customerJpaRepository = Objects.requireNonNull(customerJpaRepository);
    }

    @Override
    public Optional<Customer> customerOfId(CustomerId id) {
        return this.customerJpaRepository.findById(UUID.fromString(id.value())).map(CustomerEntity::toCustomerDomain);
    }

    @Override
    public Optional<Customer> customerOfCPF(Cpf cpf) {
        return this.customerJpaRepository.findByCpf(cpf.value()).map(CustomerEntity::toCustomerDomain);
    }

    @Override
    public Optional<Customer> customerOfEmail(Email email) {
        return this.customerJpaRepository.findByEmail(email.value()).map(CustomerEntity::toCustomerDomain);
    }

    @Override
    @Transactional
    public Customer create(Customer customer) {
        return this.customerJpaRepository.save(CustomerEntity.of(customer)).toCustomerDomain();
    }

    @Override
    @Transactional
    public Customer update(Customer customer) {
        return this.customerJpaRepository.save(CustomerEntity.of(customer)).toCustomerDomain();
    }

    @Override
    public void deleteAll() {
        this.customerJpaRepository.deleteAll();
    }
}
