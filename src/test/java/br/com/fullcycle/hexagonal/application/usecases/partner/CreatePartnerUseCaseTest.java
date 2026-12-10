package br.com.fullcycle.hexagonal.application.usecases.partner;

import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;
import br.com.fullcycle.hexagonal.application.repository.InMemoryPartnerRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CreatePartnerUseCaseTest {


    @Test
    @DisplayName("Deve criar um partner")
    public void testCreate() {

        // given
        final String expectedCNPJ = "41.536.538/0001-00";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final var createInput = new CreatePartnerUseCase.Input(expectedCNPJ, expectedEmail, expectedName);

        // when
        PartnerRepository partnerRepository = new InMemoryPartnerRepository();

        final CreatePartnerUseCase useCase = new CreatePartnerUseCase(partnerRepository);
        final CreatePartnerUseCase.Output output = useCase.execute(createInput);

        // then
        assertNotNull(output.id());
        assertEquals(expectedCNPJ, output.cnpj());
        assertEquals(expectedEmail, output.email());
        assertEquals(expectedName, output.name());
    }

    @Test
    @DisplayName("Não dece cadastrar um partner com CNPJ duplicado")
    public void testCreateWithDuplicatedCNPJShouldFail() {

        // given
        final String expectedCNPJ = "41.365.380/0001-00";
        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final CreatePartnerUseCase.Input createInput = new
                CreatePartnerUseCase.Input(expectedCNPJ, expectedEmail, expectedName);

        Partner aPartner = Partner.newPartner(expectedName, expectedCNPJ, expectedEmail);

        // when
        PartnerRepository partnerRepository = new InMemoryPartnerRepository();
        partnerRepository.create(aPartner);

        CreatePartnerUseCase useCase = new CreatePartnerUseCase(partnerRepository);

        // then
        assertThrows(ValidationException.class, () -> useCase.execute(createInput));
    }

    @Test
    @DisplayName("Não dece cadastrar um document com email duplicado")
    public void testCreateWithDuplicatedEmailShouldFail() {

        // given
        final String expectedCNPJ = "41.365.383/0001-00";
        final String otherCNPJ = "41.365.384/0001-00";

        final String expectedEmail = "john.doe@gmail.com";
        final String expectedName = "John Doe";

        final var createInput = new CreatePartnerUseCase.Input(expectedCNPJ, expectedEmail, expectedName);

        Partner aPartner = Partner.newPartner(expectedName, otherCNPJ, expectedEmail);

        // when
        PartnerRepository partnerRepository = new InMemoryPartnerRepository();
        partnerRepository.create(aPartner);

        final CreatePartnerUseCase useCase = new CreatePartnerUseCase(partnerRepository);

        // then
        assertThrows(ValidationException.class, () -> useCase.execute(createInput));
    }
}
