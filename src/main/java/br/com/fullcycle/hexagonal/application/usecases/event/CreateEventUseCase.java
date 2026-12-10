package br.com.fullcycle.hexagonal.application.usecases.event;

import br.com.fullcycle.hexagonal.application.usecases.UseCase;
import br.com.fullcycle.hexagonal.application.domain.event.Event;
import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.domain.partner.PartnerId;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.repositories.EventRepository;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class CreateEventUseCase extends UseCase<CreateEventUseCase.Input, CreateEventUseCase.Output> {

    private final EventRepository eventRepository;
    private final PartnerRepository partnerRepository;

    public CreateEventUseCase(EventRepository eventRepository, PartnerRepository partnerRepository) {
        this.eventRepository = eventRepository;
        this.partnerRepository = partnerRepository;
    }

    @Override
    public Output execute(Input input) {

        Partner partner = partnerRepository.PartnerOfId(PartnerId.with(input.partnerId))
                .orElseThrow(() -> new ValidationException("Partner not found"));

        var event = Event.newEvent(
                input.name, LocalDate.parse(input.date, DateTimeFormatter.ISO_DATE).toString(), input.totalSpots, partner);

        event = eventRepository.create(event);

        return new Output(
                event.getEventId().value(),
                input.date,
                event.getName().value(),
                event.getTotalSpots(),
                input.partnerId);
    }

    public record Input(String date, String name, String partnerId, Integer totalSpots){}

    public record Output(String id, String date, String name, int totalSpots, String partnerId){}
}
