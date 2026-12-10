package br.com.fullcycle.hexagonal.infra.jpa.entities;

import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.domain.partner.PartnerId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "partners")
public class PartnerEntity {

    @Id
    private UUID id;

    private String name;

    private String cnpj;

    private String email;

    public PartnerEntity() {
    }

    public PartnerEntity(UUID id, String name, String cnpj, String email) {
        this.id = id;
        this.name = name;
        this.cnpj = cnpj;
        this.email = email;
    }

    public static PartnerEntity of(Partner partner) {
        return new PartnerEntity(
                UUID.fromString(partner.getId().value()),
                partner.getName().value(),
                partner.getDocument().value(),
                partner.getEmail().value()
        );
    }

    public Partner toPartnerDomain() {
        return new Partner(
                PartnerId.with(id.toString()), name, cnpj, email);
    }
}
