package br.com.fullcycle.hexagonal.controllers;

import br.com.fullcycle.hexagonal.infra.dtos.NewPartnerDTO;
import br.com.fullcycle.hexagonal.infra.jpa.repositories.PartnerJpaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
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
class PartnerControllerIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private PartnerJpaRepository partnerRepository;

    private static final String NAME = "John Doe";
    private static final String DOCUMENT = "12.345.678/0001-90";
    private static final String EMAIL = "john.doe@gmail.com";

    @AfterEach
    void tearDown() {
        partnerRepository.deleteAll();
    }

    @Test
    @DisplayName("Deve criar um parceiro")
    void testCreate() throws Exception {
        var partner = createPartner(NAME, DOCUMENT, EMAIL);

        var result = mvc.perform(MockMvcRequestBuilders.post("/partners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(partner)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.header().exists("Location"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").isString())
                .andReturn().getResponse().getContentAsByteArray();

        var actualResponse = mapper.readTree(result);
        assertEquals(NAME, actualResponse.get("name").asText());
        assertEquals(DOCUMENT, actualResponse.get("cnpj").asText());
        assertEquals(EMAIL, actualResponse.get("email").asText());
    }

    @Test
    @DisplayName("Não deve cadastrar um parceiro com CNPJ duplicado")
    void testCreateWithDuplicatedCnpjShouldFail() throws Exception {
        createPartnerThroughController(createPartner(NAME, DOCUMENT, EMAIL));

        mvc.perform(MockMvcRequestBuilders.post("/partners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(createPartner(NAME, DOCUMENT, "john.doe2@gmail.com"))))
                .andExpect(MockMvcResultMatchers.status().isUnprocessableEntity())
                .andExpect(MockMvcResultMatchers.content().string("Partner already exists"));
    }

    @Test
    @DisplayName("Não deve cadastrar um parceiro com e-mail duplicado")
    void testCreateWithDuplicatedEmailShouldFail() throws Exception {
        createPartnerThroughController(createPartner(NAME, DOCUMENT, EMAIL));

        mvc.perform(MockMvcRequestBuilders.post("/partners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(createPartner(NAME, "98.765.432/0001-10", EMAIL))))
                .andExpect(MockMvcResultMatchers.status().isUnprocessableEntity())
                .andExpect(MockMvcResultMatchers.content().string("Partner already exists"));
    }

    @Test
    @DisplayName("Deve obter um parceiro por id")
    void testGet() throws Exception {
        var createResult = createPartnerThroughController(createPartner(NAME, DOCUMENT, EMAIL));
        var partnerId = mapper.readTree(createResult).get("id").asText();

        var result = mvc.perform(MockMvcRequestBuilders.get("/partners/{id}", partnerId))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn().getResponse().getContentAsByteArray();

        var actualResponse = mapper.readTree(result);
        assertEquals(partnerId, actualResponse.get("id").asText());
        assertEquals(NAME, actualResponse.get("name").asText());
        assertEquals(DOCUMENT, actualResponse.get("cnpj").asText());
        assertEquals(EMAIL, actualResponse.get("email").asText());
    }

    private byte[] createPartnerThroughController(NewPartnerDTO partner) throws Exception {
        return mvc.perform(MockMvcRequestBuilders.post("/partners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(partner)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andReturn().getResponse().getContentAsByteArray();
    }

    private static NewPartnerDTO createPartner(String name, String document, String email) {
        return new NewPartnerDTO(null, name, document, email);
    }
}