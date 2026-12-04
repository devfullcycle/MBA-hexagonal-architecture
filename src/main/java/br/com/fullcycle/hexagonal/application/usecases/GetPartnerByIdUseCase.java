package br.com.fullcycle.hexagonal.application.usecases;

import br.com.fullcycle.hexagonal.application.UseCase;
import br.com.fullcycle.hexagonal.application.agragates.PartnerId;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetPartnerByIdUseCase extends UseCase<GetPartnerByIdUseCase.Input, Optional<GetPartnerByIdUseCase.Output>> {

    private final PartnerRepository partnerRepository;

    public GetPartnerByIdUseCase(PartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    @Override
    public Optional<Output> execute(Input input) {
        return partnerRepository.PartnerOfId(PartnerId.with(input.id))
                .map(p -> new Output(
                        p.getId().value().toString(),
                        p.getDocument().value(),
                        p.getEmail().value(),
                        p.getName().value()
        ));
    }

    public record Input(String id) {
    }

    public record Output(String id, String cnpj, String email, String name) {
    }
}
