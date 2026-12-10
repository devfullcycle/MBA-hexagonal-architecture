package br.com.fullcycle.hexagonal.application.repository;

import br.com.fullcycle.hexagonal.application.domain.partner.PartnerId;
import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.domain.person.Cnpj;
import br.com.fullcycle.hexagonal.application.domain.person.Email;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class InMemoryPartnerRepository implements PartnerRepository {
    private final Map<String, Partner> partners;
    private final Map<String, Partner> partnersByCNPJ;
    private final Map<String, Partner> partnersByEmail;

    public InMemoryPartnerRepository() {
        this.partners = new HashMap<>();
        this.partnersByCNPJ = new HashMap<>();
        this.partnersByEmail = new HashMap<>();
    }

    @Override
    public Optional<Partner> PartnerOfId(PartnerId id) {
        return Optional.ofNullable(this.partners.get(Objects.requireNonNull(id).value()));
    }

    @Override
    public Optional<Partner> PartnerOfCNPJ(Cnpj cpf) {
        return Optional.ofNullable(this.partnersByCNPJ.get(Objects.requireNonNull(cpf).value()));
    }

    @Override
    public Optional<Partner> PartnerOfEmail(Email email) {
        return Optional.ofNullable(this.partnersByEmail.get(Objects.requireNonNull(email).value()));
    }

    @Override
    public Partner create(Partner Partner) {
        this.partners.put(Partner.getId().value(), Partner);
        this.partnersByCNPJ.put(Partner.getDocument().value(), Partner);
        this.partnersByEmail.put(Partner.getEmail().value(), Partner);
        return Partner;
    }

    @Override
    public Partner update(Partner Partner) {
        this.partners.put(Partner.getId().value(), Partner);
        this.partnersByCNPJ.put(Partner.getDocument().value(), Partner);
        this.partnersByEmail.put(Partner.getEmail().value(), Partner);
        return Partner;
    }

    @Override
    public void deleteAll() {
        this.partners.clear();
        this.partnersByCNPJ.clear();
        this.partnersByEmail.clear();
    }
}