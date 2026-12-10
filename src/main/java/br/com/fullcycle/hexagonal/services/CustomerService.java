package br.com.fullcycle.hexagonal.services;

import br.com.fullcycle.hexagonal.infra.jpa.entities.CustomerEntity;
import br.com.fullcycle.hexagonal.infra.jpa.repositories.CustomerJpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
public class CustomerService {

    private final CustomerJpaRepository repository;

    public CustomerService(CustomerJpaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CustomerEntity save(CustomerEntity customer) {
        return repository.save(customer);
    }

    public Optional<CustomerEntity> findById(UUID id) {
        return repository.findById(id);
    }

    public Optional<CustomerEntity> findByCpf(String cpf) {
        return repository.findByCpf(cpf);
    }

    public Optional<CustomerEntity> findByEmail(String email) {
        return repository.findByEmail(email);
    }

}
