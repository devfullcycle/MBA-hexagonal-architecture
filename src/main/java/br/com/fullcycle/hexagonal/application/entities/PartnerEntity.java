package br.com.fullcycle.hexagonal.application.entities;

import br.com.fullcycle.hexagonal.application.agragates.Cnpj;
import br.com.fullcycle.hexagonal.application.agragates.Email;
import br.com.fullcycle.hexagonal.application.agragates.Name;
import br.com.fullcycle.hexagonal.application.agragates.PartnerId;
import lombok.Getter;

@Getter
public class PartnerEntity {
    private final PartnerId id;
    private Name name;
    private Cnpj document;
    private Email email;

    public PartnerEntity(PartnerId partnerId, String name, String email, String document){
        this.id = new PartnerId(partnerId.value());
        this.name = new Name(name);
        this.email = new Email(email);
        this.document = new Cnpj(document);
    }

    public static PartnerEntity newPartner(String name, String document, String email) {
        return new PartnerEntity(PartnerId.unique(), name, email, document);
    }
}
