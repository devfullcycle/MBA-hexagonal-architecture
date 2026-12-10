package br.com.fullcycle.hexagonal.application.domain.partner;

import br.com.fullcycle.hexagonal.application.domain.person.Cnpj;
import br.com.fullcycle.hexagonal.application.domain.person.Email;
import br.com.fullcycle.hexagonal.application.domain.person.Name;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Partner {
    private final PartnerId id;
    private Name name;
    private Cnpj document;
    private Email email;

    public Partner(PartnerId partnerId, String name, String email, String document){
        this.id = new PartnerId(partnerId.value());
        this.setName(name);
        this.setEmail(email);
        this.setDocument(document);
    }

    public static Partner newPartner(String name, String document, String email) {
        return new Partner(PartnerId.unique(), name, email, document);
    }

    private void setDocument(String document){
        this.document = new Cnpj(document);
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
        Partner partner = (Partner) o;
        return Objects.equals(id, partner.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
