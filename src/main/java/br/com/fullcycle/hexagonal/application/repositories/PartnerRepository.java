package br.com.fullcycle.hexagonal.application.repositories;

import br.com.fullcycle.hexagonal.application.agragates.PartnerId;
import br.com.fullcycle.hexagonal.application.entities.PartnerEntity;

import java.util.Optional;

public interface PartnerRepository {

    Optional<PartnerEntity> PartnerOfId(PartnerId id);

    Optional<PartnerEntity> PartnerOfCNPJ(String cnpj);

    Optional<PartnerEntity> PartnerOfEmail(String email);

    PartnerEntity create(PartnerEntity partner);

    PartnerEntity update(PartnerEntity partner);
}
