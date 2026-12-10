package br.com.fullcycle.hexagonal.application.domain.event;

import br.com.fullcycle.hexagonal.application.domain.customer.Customer;
import br.com.fullcycle.hexagonal.application.domain.event.ticket.Ticket;
import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import br.com.fullcycle.hexagonal.application.domain.event.ticket.TicketStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

public class EventTest {

    @Test
    @DisplayName("Deve criar um evento")
    public void testCreateEvent() {
        // given
        final Partner partner = Partner.newPartner(
                "John Doe", "41.340.722/0001-89" ,"john.doe@example.com");

        final String expectedName = "Disney on Ice";
        final String expectedDate = "2026-12-10";
        final int expectedTotalSpots = 10;
        final String expectedPartnerId = partner.getId().value();

        // when
        final var actualEvent = Event.newEvent(expectedName, expectedDate, expectedTotalSpots, partner);

        // then
        assertNotNull(actualEvent.getEventId());
        assertEquals(expectedDate, actualEvent.getDate().format(DateTimeFormatter.ISO_LOCAL_DATE));
        assertEquals(expectedName, actualEvent.getName().value());
        assertEquals(expectedTotalSpots, actualEvent.getTotalSpots());
        assertEquals(expectedPartnerId, actualEvent.getPartnerId().value());
    }

    @Test
    @DisplayName("Não deve criar um evento com nome inválido")
    public void testNotShouldCreateEventWithInvalidName() {
        // given
        final String expectedMessageException = "Name cannot be null";
        final Partner partner = Partner.newPartner(
                "John Doe", "41.340.722/0001-89" ,"john.doe@example.com");

        final String date = "2026-12-10";
        final int totalSpots = 10;

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Event.newEvent(null, date, totalSpots, partner));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Não deve criar um evento com data inválida")
    public void testNotShouldCreateEventWithInvalidDate() {
        // given
        final String expectedMessageException = "Event date cannot be null";
        final Partner partner = Partner.newPartner(
                "John Doe", "41.340.722/0001-89" ,"john.doe@example.com");

        final String name = "Disney";
        final int totalSpots = 10;

        // when
        ValidationException actualError = assertThrows(ValidationException.class,
                () -> Event.newEvent(name, "20261210", totalSpots, partner));

        // then
        assertEquals(expectedMessageException, actualError.getMessage());
    }

    @Test
    @DisplayName("Deve reservar um ticket")
    public void testeReserveTicket() {
        // given
        final Partner partner = Partner.newPartner(
                "John Doe", "41.340.722/0001-89" ,"john.doe@example.com");

        final var customer = Customer.newCustomer(
                "John Doe", "123.456.789-01", "john.doe@gmail.com");

        final String expectedNameEvent = "Disney on Ice";
        final String expectedDateEvent = "2026-12-10";
        final String expectedPartnerId = partner.getId().value();
        final int expectedTotalSpotsEvent = 2;
        final int expectedSizeTickets = 1;
        final int expectedTicketOrder = 1;

        final Event event = Event.newEvent(
                expectedNameEvent, expectedDateEvent, expectedTotalSpotsEvent, partner);

        final var expectedEventId = event.getEventId();
        final var expectedCustomerId = customer.getId();

        // when
        final Ticket ticket = event.reserveTicket(customer.getId());

        // then

        // event
        assertNotNull(expectedEventId);
        assertEquals(expectedDateEvent, event.getDate().format(DateTimeFormatter.ISO_LOCAL_DATE));
        assertEquals(expectedNameEvent, event.getName().value());
        assertEquals(expectedTotalSpotsEvent, event.getTotalSpots());
        assertEquals(expectedPartnerId, event.getPartnerId().value());
        assertEquals(expectedSizeTickets, event.getTickets().size());

        // ticket
        assertNull(ticket.getPaidAt());
        assertNotNull(ticket.getTicketId());
        assertNotNull(ticket.getReservedAt());
        assertEquals(expectedCustomerId, ticket.getCustomerId());
        assertEquals(expectedEventId, ticket.getEventId());
        assertEquals(TicketStatus.PENDING, ticket.getStatus());

        // event ticket
        final EventTicket eventTickets = event.getTickets().iterator().next();
        assertEquals(expectedTicketOrder, eventTickets.getOrdering());
        assertEquals(expectedEventId, eventTickets.getEventId());
        assertEquals(expectedCustomerId, eventTickets.getCustomerId());
        assertEquals(ticket.getTicketId(), eventTickets.getTicketId());
    }

    @Test
    @DisplayName("Não deve reservar um ticket quando o evento estiver esgotado")
    public void testeShouldNotReserveTicketWhenEventSoldOut() {
        // given
        final Partner partner = Partner.newPartner(
                "John Doe", "41.340.722/0001-89" ,"john.doe@example.com");

        final var customer = Customer.newCustomer(
                "John Doe", "123.456.789-01", "john.doe@gmail.com");

        final var customer2 = Customer.newCustomer(
                "John Doe2", "128.456.789-01", "john.doe2@gmail.com");

        final String expectedNameEvent = "Disney on Ice";
        final String expectedDateEvent = "2026-12-10";
        final int expectedTotalSpotsEvent = 1;

        final Event event = Event.newEvent(
                expectedNameEvent, expectedDateEvent, expectedTotalSpotsEvent, partner);

        // when
        event.reserveTicket(customer.getId());
        final var exception = assertThrows(ValidationException.class,
                () -> event.reserveTicket(customer2.getId()));

        // then
        assertEquals("No more spots available", exception.getMessage());
    }

    @Test
    @DisplayName("Não deve reservar 2 tickets para o mesmo cliente")
    public void testeShouldNotReserveTwoTicketsForSameClient() {
        // given
        final Partner partner = Partner.newPartner(
                "John Doe", "41.340.722/0001-89" ,"john.doe@example.com");

        final var customer = Customer.newCustomer(
                "John Doe", "123.456.789-01", "john.doe@gmail.com");

        final String expectedNameEvent = "Disney on Ice";
        final String expectedDateEvent = "2026-12-10";
        final int expectedTotalSpotsEvent = 1;

        final Event event = Event.newEvent(
                expectedNameEvent, expectedDateEvent, expectedTotalSpotsEvent, partner);

        // when
        event.reserveTicket(customer.getId());
        final var exception = assertThrows(ValidationException.class,
                () -> event.reserveTicket(customer.getId()));

        // then
        assertEquals("Ticket already reserved", exception.getMessage());
    }
}
