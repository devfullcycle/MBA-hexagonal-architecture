package br.com.fullcycle.hexagonal.application.usecases;

import br.com.fullcycle.hexagonal.application.agragates.CustomerId;
import br.com.fullcycle.hexagonal.application.entities.CustomerEntity;
import br.com.fullcycle.hexagonal.application.repositories.CustomerRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class InMemoryCustomerRepository implements CustomerRepository {
    private final Map<String, CustomerEntity> customers;
    private final Map<String, CustomerEntity> customersByCPF;
    private final Map<String, CustomerEntity> customersByEmail;

    public InMemoryCustomerRepository() {
        this.customers = new HashMap<>();
        this.customersByCPF = new HashMap<>();
        this.customersByEmail = new HashMap<>();
    }

    @Override
    public Optional<CustomerEntity> customerOfId(CustomerId id) {
        return Optional.ofNullable(this.customers.get(Objects.requireNonNull(id).value().toString()));
    }

    @Override
    public Optional<CustomerEntity> customerOfCPF(String cpf) {
        return Optional.ofNullable(this.customersByCPF.get(Objects.requireNonNull(cpf)));
    }

    @Override
    public Optional<CustomerEntity> customerOfEmail(String email) {
        return Optional.ofNullable(this.customersByEmail.get(Objects.requireNonNull(email)));
    }

    @Override
    public CustomerEntity create(CustomerEntity customer) {
        this.customers.put(customer.getId().value().toString(), customer);
        this.customersByCPF.put(customer.getDocument().value(), customer);
        this.customersByEmail.put(customer.getEmail().value(), customer);
        return customer;
    }

    @Override
    public CustomerEntity update(CustomerEntity customer) {
        this.customers.put(customer.getId().value().toString(), customer);
        this.customersByCPF.put(customer.getDocument().value(), customer);
        this.customersByEmail.put(customer.getEmail().value(), customer);
        return customer;
    }
}