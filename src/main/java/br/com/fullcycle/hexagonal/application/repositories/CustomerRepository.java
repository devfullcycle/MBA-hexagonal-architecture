package br.com.fullcycle.hexagonal.application.repositories;

import br.com.fullcycle.hexagonal.application.agragates.CustomerId;
import br.com.fullcycle.hexagonal.application.entities.CustomerEntity;

import java.util.Optional;

public interface CustomerRepository {

    Optional<CustomerEntity> customerOfId(CustomerId id);

    Optional<CustomerEntity> customerOfCPF(String cpf);

    Optional<CustomerEntity> customerOfEmail(String email);

    CustomerEntity create(CustomerEntity customer);

    CustomerEntity update(CustomerEntity customer);
}
