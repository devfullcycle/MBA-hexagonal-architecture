package br.com.fullcycle.hexagonal.application.domain.event;

import br.com.fullcycle.hexagonal.application.domain.person.Name;
import br.com.fullcycle.hexagonal.application.domain.event.ticket.Ticket;
import br.com.fullcycle.hexagonal.application.domain.customer.CustomerId;
import br.com.fullcycle.hexagonal.application.domain.partner.Partner;
import br.com.fullcycle.hexagonal.application.domain.partner.PartnerId;
import br.com.fullcycle.hexagonal.application.exceptions.ValidationException;
import lombok.Getter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
public class Event {

    private static final Integer ONE = 1;

    private final EventId eventId;
    private Name name;
    private LocalDate date;
    private int totalSpots;
    private PartnerId partnerId;
    private final Set<EventTicket> tickets;

    public Event(
            EventId id,
            String name,
            String date,
            Integer totalSpots,
            PartnerId partnerId,
            Set<EventTicket> tickets) {
        this(id, tickets);
        this.setName(name);
        this.setDate(date);
        this.setTotalSpots(totalSpots);
        this.setPartnerId(partnerId);
    }

    private Event(EventId eventId, Set<EventTicket> tickets) {
        this.eventId = new EventId(eventId.value());
        this.tickets = tickets != null ? tickets : new HashSet<>(0);
    }

    public static Event newEvent(String name, String date, Integer totalSpots, Partner partner) {
        return new Event(EventId.unique(), name, date, totalSpots, partner.getId(), null);
    }

    public static Event restore(
            String id,
            String name,
            String date,
            int totalSpots,
            String partnerId,
            Set<EventTicket> collect) {
        return new Event(
                EventId.with(id),
                name,
                date,
                totalSpots,
                PartnerId.with(partnerId),
                collect
        );
    }

    public Ticket reserveTicket(CustomerId customerId) {
        this.tickets.stream()
                .filter(it -> Objects.equals(it.getCustomerId(), customerId))
                .findFirst()
                .ifPresent(it -> {
                    throw new ValidationException("Ticket already reserved");
                });

        if (totalSpots < tickets.size() + ONE) {
            throw new ValidationException("No more spots available");
        }

        Ticket newTicket = Ticket.newTicket(customerId, eventId);
        this.tickets.add(new EventTicket(newTicket.getTicketId(), eventId, customerId, tickets.size() + ONE));

        return newTicket;
    }

    private void setName(String name){
        this.name = new Name(name);
    }

    private void setDate(String date) {
        if (date == null) throw new ValidationException("Event date cannot be null");

        try {
            this.date = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (Exception e) {
            throw new ValidationException("Event date cannot be null", e);
        }
    }

    private void setTotalSpots(Integer totalSpots) {
        if (totalSpots == null) throw new ValidationException("Event total spots cannot be null");
        this.totalSpots = totalSpots;
    }

    private void setPartnerId(PartnerId partnerId) {
        if (partnerId == null) throw new ValidationException("Event partner id cannot be null");
        this.partnerId = partnerId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return Objects.equals(eventId, event.eventId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(eventId);
    }
}
