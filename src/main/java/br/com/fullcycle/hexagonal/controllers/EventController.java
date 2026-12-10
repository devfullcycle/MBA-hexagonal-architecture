package br.com.fullcycle.hexagonal.controllers;

import br.com.fullcycle.hexagonal.application.usecases.event.CreateEventUseCase;
import br.com.fullcycle.hexagonal.application.usecases.event.SubscribeCustomerToEventUseCase;
import br.com.fullcycle.hexagonal.infra.dtos.NewEventDTO;
import br.com.fullcycle.hexagonal.infra.dtos.SubscribeDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping(value = "events")
public class EventController {

    private final CreateEventUseCase createEventUseCase;
    private final SubscribeCustomerToEventUseCase subscribeCustomerToEventUseCase;

    public EventController(CreateEventUseCase createEventUseCase,
                           SubscribeCustomerToEventUseCase subscribeCustomerToEventUseCase) {
        this.createEventUseCase = createEventUseCase;
        this.subscribeCustomerToEventUseCase = subscribeCustomerToEventUseCase;
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public ResponseEntity<?> create(@RequestBody NewEventDTO dto) {
        try {
            final CreateEventUseCase.Input input = new CreateEventUseCase
                    .Input(dto.date(), dto.name(), dto.partnerId(), dto.totalSpots());

            final CreateEventUseCase.Output output = createEventUseCase.execute(input);
            return ResponseEntity.created(URI.create("/events/" + output.id())).body(output);
        } catch (Exception e) {
            return ResponseEntity.unprocessableEntity().body(e.getMessage());
        }
    }

    @Transactional
    @PostMapping(value = "/{id}/subscribe")
    public ResponseEntity<?> subscribe(@PathVariable String id, @RequestBody SubscribeDTO dto) {
        try {
            final SubscribeCustomerToEventUseCase.Input input =
                    new SubscribeCustomerToEventUseCase.Input(id, dto.customerId());

            final SubscribeCustomerToEventUseCase.Output output = subscribeCustomerToEventUseCase.execute(input);

            return ResponseEntity.ok().body(output);
        } catch (Exception e) {
            return ResponseEntity.unprocessableEntity().body(e.getMessage());
        }
    }
}
