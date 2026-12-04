package br.com.fullcycle.hexagonal.application.usecases;

import br.com.fullcycle.hexagonal.application.entities.PartnerEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GetPartnerByIdUseCaseTest {


    @Test
    @DisplayName("Deve obter partner pelo id")
    public void testGetPartnerById() {

        // given
        final String expectedCNPJ = "41.536.538/0001-00";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        PartnerEntity aPartner = PartnerEntity.newPartner(expectedName, expectedCNPJ, expectedEmail);

        final String expectedId = aPartner.getId().value().toString();
        final var input = new GetPartnerByIdUseCase.Input(expectedId);

        // when
        final var partnerRepository = new InMemoryPartnerRepository();
        partnerRepository.create(aPartner);


        final var useCase = new GetPartnerByIdUseCase(partnerRepository);
        final GetPartnerByIdUseCase.Output output = useCase.execute(input).get();

        // then
        assertEquals(expectedId, output.id());
        assertEquals(expectedCNPJ, output.cnpj());
        assertEquals(expectedEmail, output.email());
        assertEquals(expectedName, output.name());
    }

    @Test
    @DisplayName("Deve obter vazio ao tentar recuperar um partner não existente por id")
    public void testGetPartnerByIdWithInvalidId() {

        // given
        final String expectedId = UUID.randomUUID().toString();

        final var input = new GetPartnerByIdUseCase.Input(expectedId);

        // when
        final var partnerRepository = new InMemoryPartnerRepository();

        final var useCase = new GetPartnerByIdUseCase(partnerRepository);
        final Optional<GetPartnerByIdUseCase.Output> output = useCase.execute(input);

        // then
        assertTrue(output.isEmpty());
    }
}