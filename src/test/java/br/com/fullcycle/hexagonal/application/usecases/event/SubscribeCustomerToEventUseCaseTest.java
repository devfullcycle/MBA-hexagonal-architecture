package br.com.fullcycle.hexagonal.application.usecases.event;

import br.com.fullcycle.hexagonal.application.domain.customer.Customer;
import br.com.fullcycle.hexagonal.application.domain.customer.CustomerId;
import br.com.fullcycle.hexagonal.application.domain.event.Event;
import br.com.fullcycle.hexagonal.application.domain.event.EventId;
import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.repositories.TicketRepository;
import br.com.fullcycle.hexagonal.application.repository.InMemoryCustomerRepository;
import br.com.fullcycle.hexagonal.application.repository.InMemoryEventRepository;
import br.com.fullcycle.hexagonal.application.repository.InMemoryTicketRepository;
import br.com.fullcycle.hexagonal.application.domain.event.ticket.TicketStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubscribeCustomerToEventUseCaseTest {

    @Test
    @DisplayName("Deve comprar um ticket de um evento")
    public void testReserveTicket() {

        // given
        final int expectedTicketsSize = 1;

        Partner aPartner = Partner.newPartner("John Doe", "41.536.538/0001-00", "john.doe@gmail.com");
        Event anEvent = Event.newEvent("Disney", "2026-01-01", 10, aPartner);
        Customer aCustomer = Customer.newCustomer("John Doe", "123.456.789-01", "john.doe@gmail.com");

        final String customerId = aCustomer.getId().value();
        final String eventId = anEvent.getEventId().value();

        final SubscribeCustomerToEventUseCase.Input subscribeInput =
                new SubscribeCustomerToEventUseCase.Input(customerId, eventId);

        final InMemoryCustomerRepository customerRepository = new InMemoryCustomerRepository();
        final InMemoryEventRepository eventRepository = new InMemoryEventRepository();
        final TicketRepository ticketRepository = new InMemoryTicketRepository();

        customerRepository.create(aCustomer);
        eventRepository.create(anEvent);

        // when
        final var useCase = new SubscribeCustomerToEventUseCase(customerRepository, eventRepository, ticketRepository);
        final var output = useCase.execute(subscribeInput);

        // then
        assertEquals(eventId, output.eventId());
        assertNotNull(output.ticketId());
        assertNotNull(output.reservationDate());
        assertEquals(TicketStatus.PENDING.name(), output.ticketStatus());

        eventRepository.eventOfId(anEvent.getEventId()).ifPresent(it ->
                assertEquals(expectedTicketsSize, it.getTickets().size()));
    }

    @Test
    @DisplayName("não deve comprar um ticket com um cliente não existente")
    public void notShouldBuyTicketOfClientDoesntExists() {

        // given
        final String expectedError = "Customer not found";

        Partner aPartner = Partner.newPartner("John Doe", "41.536.538/0001-00", "john.doe@gmail.com");
        Event anEvent = Event.newEvent("Disney", "2026-01-01", 10, aPartner);

        final String customerId = CustomerId.unique().value();
        final String eventId = anEvent.getEventId().value();

        final SubscribeCustomerToEventUseCase.Input subscribeInput =
                new SubscribeCustomerToEventUseCase.Input(customerId, eventId);

        final InMemoryCustomerRepository customerRepository = new InMemoryCustomerRepository();
        final InMemoryEventRepository eventRepository = new InMemoryEventRepository();
        final TicketRepository ticketRepository = new InMemoryTicketRepository();

        eventRepository.create(anEvent);

        // when
        final var useCase = new SubscribeCustomerToEventUseCase(customerRepository, eventRepository, ticketRepository);
        final var actualException = assertThrows(ValidationException.class, () -> useCase.execute(subscribeInput));

        // then
        assertEquals(expectedError, actualException.getMessage());
    }

    @Test
    @DisplayName("não deve comprar um ticket de um evento que não existe")
    public void notShouldBuyTicketOfEventDoesntExists() {

        // given
        final String expectedError = "Event not found";

        Customer aCustomer = Customer.newCustomer("John Doe", "123.456.789-01", "john.doe@gmail.com");

        final String customerId = aCustomer.getId().value();
        final String eventId = EventId.unique().value();

        final SubscribeCustomerToEventUseCase.Input subscribeInput =
                new SubscribeCustomerToEventUseCase.Input(customerId, eventId);

        final InMemoryCustomerRepository customerRepository = new InMemoryCustomerRepository();
        final InMemoryEventRepository eventRepository = new InMemoryEventRepository();
        final TicketRepository ticketRepository = new InMemoryTicketRepository();

        customerRepository.create(aCustomer);

        // when
        final var useCase = new SubscribeCustomerToEventUseCase(customerRepository, eventRepository, ticketRepository);
        final var actualException = assertThrows(ValidationException.class, () -> useCase.execute(subscribeInput));

        // then
        assertEquals(expectedError, actualException.getMessage());
    }

    @Test
    @DisplayName("Um mesmo cliente não pode comprar mais de um ticket por evento")
    public void testReserveTicketMoreThanOnce() {
        // given
        final String expectedError = "Ticket already reserved";

        Partner aPartner = Partner.newPartner("John Doe", "41.536.538/0001-00", "john.doe@gmail.com");
        Customer aCustomer = Customer.newCustomer("John Doe", "123.456.789-01", "john.doe@gmail.com");
        Event aEvent = Event.newEvent("Disney", "2026-01-01", 10, aPartner);

        final String customerId = aCustomer.getId().value();
        final String eventId = aEvent.getEventId().value();

        final SubscribeCustomerToEventUseCase.Input subscribeInput =
                new SubscribeCustomerToEventUseCase.Input(customerId, eventId);

        final InMemoryCustomerRepository customerRepository = new InMemoryCustomerRepository();
        final InMemoryEventRepository eventRepository = new InMemoryEventRepository();
        final TicketRepository ticketRepository = new InMemoryTicketRepository();

        final var ticket = aEvent.reserveTicket(aCustomer.getId());

        customerRepository.create(aCustomer);
        eventRepository.create(aEvent);
        ticketRepository.create(ticket);

        // when
        final var useCase = new SubscribeCustomerToEventUseCase(customerRepository, eventRepository, ticketRepository);
        final var actualException = assertThrows(ValidationException.class, () -> useCase.execute(subscribeInput));

        // then
        assertEquals(expectedError, actualException.getMessage());
    }

    @Test
    @DisplayName("um cliente não pode comprar de um evento que não existe mais cadeiras")
    public void testReserveTicketWithoutSlots() {

        // given
        final String expectedError = "No more spots available";

        Partner aPartner = Partner.newPartner("John Doe", "41.536.538/0001-00", "john.doe@gmail.com");
        Customer aCustomer = Customer.newCustomer("John Doe", "123.456.789-01", "john.doe@gmail.com");
        Customer aCustomer2 = Customer.newCustomer("Lucas Doe", "124.456.789-01", "lucas.doe@gmail.com");
        Event aEvent = Event.newEvent("Disney", "2026-01-01", 1, aPartner);

        final String customerId = aCustomer2.getId().value();
        final String eventId = aEvent.getEventId().value();

        final SubscribeCustomerToEventUseCase.Input subscribeInput =
                new SubscribeCustomerToEventUseCase.Input(customerId, eventId);

        final InMemoryCustomerRepository customerRepository = new InMemoryCustomerRepository();
        final InMemoryEventRepository eventRepository = new InMemoryEventRepository();
        final TicketRepository ticketRepository = new InMemoryTicketRepository();

        final var ticket = aEvent.reserveTicket(aCustomer.getId());

        customerRepository.create(aCustomer);
        customerRepository.create(aCustomer2);

        eventRepository.create(aEvent);
        ticketRepository.create(ticket);

        // when
        final var useCase = new SubscribeCustomerToEventUseCase(customerRepository, eventRepository, ticketRepository);
        final var actualException = assertThrows(ValidationException.class, () -> useCase.execute(subscribeInput));

        // then
        assertEquals(expectedError, actualException.getMessage());
    }
}