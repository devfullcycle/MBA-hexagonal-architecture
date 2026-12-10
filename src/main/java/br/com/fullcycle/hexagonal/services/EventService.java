package br.com.fullcycle.hexagonal.services;

import br.com.fullcycle.hexagonal.infra.jpa.entities.EventEntity;
import br.com.fullcycle.hexagonal.infra.jpa.entities.TicketEntity;
import br.com.fullcycle.hexagonal.infra.jpa.repositories.EventJpaRepository;
import br.com.fullcycle.hexagonal.infra.jpa.repositories.TicketJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class EventService {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private EventJpaRepository eventRepository;

    @Autowired
    private TicketJpaRepository ticketRepository;

    @Transactional
    public EventEntity save(EventEntity event) {
        return eventRepository.save(event);
    }

    public Optional<EventEntity> findById(Long id) {
        return eventRepository.findById(id);
    }
    
    public Optional<TicketEntity> findTicketByEventIdAndCustomerId(UUID id, UUID customerId) {
        return ticketRepository.findByEventIdAndCustomerId(id, customerId);
    }
}
