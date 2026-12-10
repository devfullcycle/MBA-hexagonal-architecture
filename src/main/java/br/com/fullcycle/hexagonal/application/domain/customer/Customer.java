package br.com.fullcycle.hexagonal.application.domain.customer;

import br.com.fullcycle.hexagonal.application.domain.person.Cpf;
import br.com.fullcycle.hexagonal.application.domain.person.Email;
import br.com.fullcycle.hexagonal.application.domain.person.Name;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Customer {
    private final CustomerId id;
    private Name name;
    private Email email;
    private Cpf document;

    public Customer(CustomerId customerId, String name, String email, String document){
        this.id = new CustomerId(customerId.value());
        this.setName(name);
        this.setEmail(email);
        this.setDocument(document);
    }

    public static Customer newCustomer(String name, String document, String email) {
        return new Customer(CustomerId.unique(), name, email, document);
    }

    private void setDocument(String document){
        this.document = new Cpf(document);
    }

    private void setEmail(String email){
        this.email = new Email(email);
    }

    private void setName(String name){
        this.name = new Name(name);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(id, customer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
