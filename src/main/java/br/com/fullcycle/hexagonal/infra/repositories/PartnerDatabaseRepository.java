package br.com.fullcycle.hexagonal.infra.repositories;

import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.domain.partner.PartnerId;
import br.com.fullcycle.hexagonal.application.domain.person.Cnpj;
import br.com.fullcycle.hexagonal.application.domain.person.Email;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;
import br.com.fullcycle.hexagonal.infra.jpa.entities.PartnerEntity;
import br.com.fullcycle.hexagonal.infra.jpa.repositories.PartnerJpaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Component
public class PartnerDatabaseRepository implements PartnerRepository {

    private final PartnerJpaRepository partnerJpaRepository;

    public PartnerDatabaseRepository(PartnerJpaRepository partnerJpaRepository) {
        this.partnerJpaRepository = Objects.requireNonNull(partnerJpaRepository);
    }

    @Override
    public Optional<Partner> PartnerOfId(PartnerId id) {
        return this.partnerJpaRepository.findById(UUID.fromString(id.value()))
                .map(PartnerEntity::toPartnerDomain);
    }

    @Override
    public Optional<Partner> PartnerOfCNPJ(Cnpj cnpj) {
        return this.partnerJpaRepository.findByCnpj(cnpj.value())
                .map(PartnerEntity::toPartnerDomain);
    }

    @Override
    public Optional<Partner> PartnerOfEmail(Email email) {
        return this.partnerJpaRepository.findByEmail(email.value())
                .map(PartnerEntity::toPartnerDomain);
    }

    @Override
    @Transactional
    public Partner create(Partner partner) {
        return this.partnerJpaRepository.save(PartnerEntity.of(partner)).toPartnerDomain();
    }

    @Override
    @Transactional
    public Partner update(Partner partner) {
        return this.partnerJpaRepository.save(PartnerEntity.of(partner)).toPartnerDomain();
    }

    @Override
    public void deleteAll() {
        this.partnerJpaRepository.deleteAll();
    }
}
