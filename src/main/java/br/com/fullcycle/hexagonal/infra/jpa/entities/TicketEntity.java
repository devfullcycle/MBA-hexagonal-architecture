package br.com.fullcycle.hexagonal.infra.jpa.entities;

import br.com.fullcycle.hexagonal.application.domain.customer.CustomerId;
import br.com.fullcycle.hexagonal.application.domain.event.EventId;
import br.com.fullcycle.hexagonal.application.domain.event.ticket.Ticket;
import br.com.fullcycle.hexagonal.application.domain.event.ticket.TicketId;
import br.com.fullcycle.hexagonal.application.domain.event.ticket.TicketStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "tickets")
public class TicketEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    private UUID customerId;

    @ManyToOne(fetch = FetchType.LAZY)
    private UUID eventId;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    private Instant paidAt;

    private Instant reservedAt;

    public TicketEntity() {
    }

    public TicketEntity(
            UUID id,
            UUID customerId,
            UUID eventId,
            TicketStatus status,
            Instant paidAt,
            Instant reservedAt) {
        this.id = id;
        this.customerId = customerId;
        this.eventId = eventId;
        this.status = status;
        this.paidAt = paidAt;
        this.reservedAt = reservedAt;
    }

    public static TicketEntity of(Ticket ticket) {
        return new TicketEntity(
                UUID.fromString(ticket.getTicketId().value()),
                UUID.fromString(ticket.getCustomerId().value()),
                UUID.fromString(ticket.getEventId().value()),
                ticket.getStatus(),
                ticket.getPaidAt(),
                ticket.getReservedAt()
        );
    }

    public Ticket toTicketDomain() {
        return new Ticket(
                TicketId.with(this.id.toString()),
                CustomerId.with(this.customerId.toString()),
                EventId.with(this.eventId.toString()),
                this.status,
                this.paidAt,
                this.reservedAt
        );
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TicketEntity that = (TicketEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
