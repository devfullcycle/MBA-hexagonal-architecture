package br.com.fullcycle.hexagonal.application.usecases;

import br.com.fullcycle.hexagonal.application.agragates.PartnerId;
import br.com.fullcycle.hexagonal.application.entities.PartnerEntity;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class InMemoryPartnerRepository implements PartnerRepository {
    private final Map<String, PartnerEntity> partners;
    private final Map<String, PartnerEntity> partnersByCNPJ;
    private final Map<String, PartnerEntity> partnersByEmail;

    public InMemoryPartnerRepository() {
        this.partners = new HashMap<>();
        this.partnersByCNPJ = new HashMap<>();
        this.partnersByEmail = new HashMap<>();
    }

    @Override
    public Optional<PartnerEntity> PartnerOfId(PartnerId id) {
        return Optional.ofNullable(this.partners.get(Objects.requireNonNull(id).value().toString()));
    }

    @Override
    public Optional<PartnerEntity> PartnerOfCNPJ(String cpf) {
        return Optional.ofNullable(this.partnersByCNPJ.get(Objects.requireNonNull(cpf)));
    }

    @Override
    public Optional<PartnerEntity> PartnerOfEmail(String email) {
        return Optional.ofNullable(this.partnersByEmail.get(Objects.requireNonNull(email)));
    }

    @Override
    public PartnerEntity create(PartnerEntity Partner) {
        this.partners.put(Partner.getId().value().toString(), Partner);
        this.partnersByCNPJ.put(Partner.getDocument().value(), Partner);
        this.partnersByEmail.put(Partner.getEmail().value(), Partner);
        return Partner;
    }

    @Override
    public PartnerEntity update(PartnerEntity Partner) {
        this.partners.put(Partner.getId().value().toString(), Partner);
        this.partnersByCNPJ.put(Partner.getDocument().value(), Partner);
        this.partnersByEmail.put(Partner.getEmail().value(), Partner);
        return Partner;
    }
}