package br.com.fullcycle.hexagonal.controllers;

import br.com.fullcycle.hexagonal.infra.dtos.NewCustomerDTO;
import br.com.fullcycle.hexagonal.infra.dtos.NewEventDTO;
import br.com.fullcycle.hexagonal.infra.dtos.NewPartnerDTO;
import br.com.fullcycle.hexagonal.infra.dtos.SubscribeDTO;
import br.com.fullcycle.hexagonal.application.repositories.CustomerRepository;
import br.com.fullcycle.hexagonal.application.repositories.EventRepository;
import br.com.fullcycle.hexagonal.application.repositories.PartnerRepository;
import br.com.fullcycle.hexagonal.application.repositories.TicketRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ActiveProfiles("test")
@AutoConfigureMockMvc
@SpringBootTest
class EventControllerIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PartnerRepository partnerRepository;

    @BeforeEach
    void tearDown() {
        ticketRepository.deleteAll();
        eventRepository.deleteAll();
        customerRepository.deleteAll();
        partnerRepository.deleteAll();
    }

    @Test
    @DisplayName("Deve criar um evento")
    void testCreate() throws Exception {
        var partnerId = createPartner();
        var event = new NewEventDTO("Show", "2026-12-10", 10, partnerId);

        var result = mvc.perform(MockMvcRequestBuilders.post("/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(event)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.header().exists("Location"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").isString())
                .andReturn().getResponse().getContentAsByteArray();

        var actualResponse = mapper.readTree(result);
        assertEquals(event.name(), actualResponse.get("name").asText());
        assertEquals(event.date(), actualResponse.get("date").asText());
        assertEquals(event.totalSpots(), actualResponse.get("totalSpots").asInt());
        assertEquals(partnerId, actualResponse.get("partnerId").asText());
    }

    @Test
    @DisplayName("Deve inscrever um cliente em um evento")
    void testSubscribeCustomer() throws Exception {
        var customerId = createCustomer();
        var partnerId = createPartner();
        var eventId = createEvent(partnerId);

        var result = mvc.perform(MockMvcRequestBuilders.post("/events/{id}/subscribe", eventId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(new SubscribeDTO(customerId, eventId))))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.eventId").value(eventId))
                .andExpect(MockMvcResultMatchers.jsonPath("$.ticketId").isString())
                .andExpect(MockMvcResultMatchers.jsonPath("$.ticketStatus").value("PENDING"))
                .andReturn().getResponse().getContentAsByteArray();

        assertEquals(eventId, mapper.readTree(result).get("eventId").asText());
    }

    private String createCustomer() throws Exception {
        var customer = new NewCustomerDTO("John Doe", "123.456.789-01", "john.doe@gmail.com");
        var result = mvc.perform(MockMvcRequestBuilders.post("/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(customer)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn().getResponse().getContentAsByteArray();
        return mapper.readTree(result).get("id").asText();
    }

    private String createPartner() throws Exception {
        var partner = new NewPartnerDTO(null, "Acme", "12.345.678/0001-90", "acme@example.com");
        var result = mvc.perform(MockMvcRequestBuilders.post("/partners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(partner)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn().getResponse().getContentAsByteArray();
        return mapper.readTree(result).get("id").asText();
    }

    private String createEvent(String partnerId) throws Exception {
        var event = new NewEventDTO("Show", "2026-12-10", 10, partnerId);
        var result = mvc.perform(MockMvcRequestBuilders.post("/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(event)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn().getResponse().getContentAsByteArray();
        return mapper.readTree(result).get("id").asText();
    }
}