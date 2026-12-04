package br.com.fullcycle.hexagonal.application.usecases;

import br.com.fullcycle.hexagonal.application.UseCase;
import br.com.fullcycle.hexagonal.application.entities.PartnerEntity;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;
import org.springframework.stereotype.Service;

@Service
public class CreatePartnerUseCase extends UseCase<CreatePartnerUseCase.Input, CreatePartnerUseCase.Output> {

    private final PartnerRepository partnerRepository;

    public CreatePartnerUseCase(PartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    @Override
    public CreatePartnerUseCase.Output execute(Input input) {
        if (partnerRepository.PartnerOfCNPJ(input.document).isPresent()) {
            throw new ValidationException("Partner already exists");
        }
        if (partnerRepository.PartnerOfEmail(input.email).isPresent()) {
            throw new ValidationException("Partner already exists");
        }

        PartnerEntity partner = PartnerEntity.newPartner(input.name, input.document, input.email);
        partner = partnerRepository.create(partner);

        return new Output(
                partner.getId().value().toString(),
                partner.getDocument().value(),
                partner.getEmail().value(),
                partner.getName().value()
        );
    }

    public record Input(String document, String email, String name){}
    public record Output(String id, String cnpj, String email, String name){}
}
