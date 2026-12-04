package br.com.fullcycle.hexagonal.application.entities;

import br.com.fullcycle.hexagonal.application.agragates.Cpf;
import br.com.fullcycle.hexagonal.application.agragates.CustomerId;
import br.com.fullcycle.hexagonal.application.agragates.Email;
import br.com.fullcycle.hexagonal.application.agragates.Name;
import lombok.Getter;

@Getter
public class CustomerEntity {
    private final CustomerId id;
    private Name name;
    private Email email;
    private Cpf document;

    public CustomerEntity(CustomerId customerId, String name, String email, String document){
        this.id = new CustomerId(customerId.value());
        this.name = new Name(name);
        this.email = new Email(email);
        this.document = new Cpf(document);
    }

    public static CustomerEntity newCustomer(String name, String document, String email) {
        return new CustomerEntity(CustomerId.unique(), name, email, document);
    }
}
