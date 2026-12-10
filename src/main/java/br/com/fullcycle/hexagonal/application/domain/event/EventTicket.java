package br.com.fullcycle.hexagonal.application.domain.event;

import br.com.fullcycle.hexagonal.application.domain.event.ticket.TicketId;
import br.com.fullcycle.hexagonal.application.domain.customer.CustomerId;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import lombok.Getter;

@Getter
public class EventTicket {

    private final TicketId ticketId;
    private final EventId eventId;
    private final CustomerId customerId;
    private int ordering;

    protected EventTicket(TicketId ticketId, EventId eventId, CustomerId customerId, int ordering) {

        if (eventId == null) {
            throw new ValidationException("Invalid value for EventId");
        }

        if (customerId == null) {
            throw new ValidationException("Invalid value for CustomerId");
        }

        this.ticketId = new TicketId(ticketId.value());
        this.eventId = eventId;
        this.ordering = ordering;
        this.customerId = customerId;
    }

    public void setOrdering(Integer ordering) {
        if (ordering == null) {
            throw new ValidationException("Invalid value for ordering");
        }
        this.ordering = ordering;
    }
}