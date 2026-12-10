package br.com.fullcycle.hexagonal.application.repositories;

import br.com.fullcycle.hexagonal.application.domain.partner.PartnerId;
import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.domain.person.Cnpj;
import br.com.fullcycle.hexagonal.application.domain.person.Email;

import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> PartnerOfId(PartnerId id);

    Optional<Partner> PartnerOfCNPJ(Cnpj cnpj);

    Optional<Partner> PartnerOfEmail(Email email);

    Partner create(Partner partner);

    Partner update(Partner partner);

    void deleteAll();
}
