package br.com.fullcycle.hexagonal.infra.jpa.entities;

import br.com.fullcycle.hexagonal.application.domain.event.Event;
import br.com.fullcycle.hexagonal.application.domain.event.EventTicket;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static jakarta.persistence.GenerationType.IDENTITY;

@Getter
@Setter
@Entity
@Table(name = "events")
public class EventEntity {

    @Id
    private UUID id;

    private String name;

    private LocalDate date;

    private int totalSpots;

    private UUID partnerId;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "event")
    private Set<EventTicketEntity> tickets;

    public EventEntity() {
        this.tickets = new HashSet<>();
    }

    public EventEntity(UUID id, String name, LocalDate date, int totalSpots, UUID partnerId) {
        this();
        this.id = id;
        this.name = name;
        this.date = date;
        this.totalSpots = totalSpots;
        this.partnerId = partnerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EventEntity event = (EventEntity) o;
        return Objects.equals(id, event.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    private void addTicket(EventTicket ticket) {
        this.tickets.add(EventTicketEntity.of(this, ticket));
    }

    public static EventEntity of(Event event) {
        final var entity = new EventEntity(
                UUID.fromString(event.getEventId().value()),
                event.getName().value(),
                event.getDate(),
                event.getTotalSpots(),
                UUID.fromString(event.getPartnerId().value())
        );

        event.getTickets().forEach(entity::addTicket);
        return entity;
    }

    public Event toEvent() {
        return Event.restore(
                this.getId().toString(),
                this.name,
                this.date.format(DateTimeFormatter.ISO_LOCAL_DATE),
                this.totalSpots,
                this.partnerId.toString(),
                this.tickets.stream()
                        .map(EventTicketEntity::toEventTicketDomain)
                        .collect(Collectors.toSet())
        );
    }
}
