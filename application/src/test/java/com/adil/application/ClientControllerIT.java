package com.adil.application;

import com.adil.application.dto.ClientDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;


import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = Application.class)
@AutoConfigureMockMvc
@Transactional
class ClientControllerIT {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper objectMapper;

    private PodamFactory podamFactory;

    @BeforeEach
    void setUp() {
        podamFactory = new PodamFactoryImpl();
    }


    @Test
    void shouldGetAllClients() throws Exception {
        mvc.perform(get("/api/v1/client/all-clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(8)));
    }

    @Test
    void shouldGetClientById() throws Exception {
        mvc.perform(get("/api/v1/client/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3L))
                .andExpect(jsonPath("$.firstname").value("Youssef"))
                .andExpect(jsonPath("$.lastname").value("Kabbaj"))
                .andExpect(jsonPath("$.email").value("youssef.kabbaj@example.com"))
                .andExpect(jsonPath("$.adresse").value("88 boulevard Zerktouni, Marrakech"));
    }

    @Test
    void shouldCreateClient() throws Exception {
        // Given
        ClientDTO clientDTO = podamFactory.manufacturePojo(ClientDTO.class);
        clientDTO.setId(null);
        // When & Then
        mvc.perform(post("/api/v1/client/create-client")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(clientDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstname").value(clientDTO.getFirstname()))
                .andExpect(jsonPath("$.lastname").value(clientDTO.getLastname()))
                .andExpect(jsonPath("$.email").value(clientDTO.getEmail()));
    }

    @Test
    void shouldUpdateClient() throws Exception {
        // 1. Créer un client d'abord
        ClientDTO clientDTO = podamFactory.manufacturePojo(ClientDTO.class);
        clientDTO.setId(2L);

        mvc.perform(put("/api/v1/client/update-client")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(clientDTO)))
                .andExpect(status().isAccepted());
    }

//    @Test
//    void shouldDeleteClient() throws Exception {
//        mvc.perform(delete("/api/v1/client/delete-client/11")
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(status().isAccepted());
//    }
}