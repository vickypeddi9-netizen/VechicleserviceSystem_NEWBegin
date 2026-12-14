package com.example.vehicleregistration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void healthEndpointReturnsUpStatus() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void customerCanBeCreatedRetrievedUpdatedAndDeleted() throws Exception {
        String response = mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Alex Morgan\",\"phoneNumber\":\"555-0100\",\"address\":\"1 Main St\"}"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        JsonNode customer = objectMapper.readTree(response);
        String id = customer.get("id").asText();

        mockMvc.perform(get("/api/customers/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alex Morgan"));

        mockMvc.perform(put("/api/customers/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Alex M.\",\"phoneNumber\":\"555-0100\",\"address\":\"2 Main St\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address").value("2 Main St"));

        mockMvc.perform(delete("/api/customers/{id}", id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/customers/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void vehicleCanBeCreatedAndRetrieved() throws Exception {
        String response = mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"registrationNumber\":\"ABC123\",\"brand\":\"Toyota\",\"model\":\"Corolla\",\"vehicleType\":\"Sedan\"}"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        String id = objectMapper.readTree(response).get("id").asText();

        mockMvc.perform(get("/api/vehicles/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.registrationNumber").value("ABC123"));
    }

    @Test
    void repeatedCustomerRegistrationWithSamePhoneReturnsExistingCustomer() throws Exception {
        String payload = "{\"name\":\"Sam Lee\",\"phoneNumber\":\"555-0200\",\"address\":\"10 Oak St\"}";
        String firstResponse = mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String repeatedResponse = mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Different Name\",\"phoneNumber\":\" 555-0200 \",\"address\":\"Different address\"}"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        org.junit.jupiter.api.Assertions.assertEquals(
                objectMapper.readTree(firstResponse).get("id"),
                objectMapper.readTree(repeatedResponse).get("id"));
        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.phoneNumber == '555-0200')]").exists());
    }

    @Test
    void repeatedVehicleRegistrationReturnsExistingVehicle() throws Exception {
        String firstResponse = mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"registrationNumber\":\"IDEM-100\",\"brand\":\"Honda\",\"model\":\"Civic\",\"vehicleType\":\"Sedan\"}"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String repeatedResponse = mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"registrationNumber\":\" idem-100 \",\"brand\":\"Different\",\"model\":\"Other\",\"vehicleType\":\"SUV\"}"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        org.junit.jupiter.api.Assertions.assertEquals(
                objectMapper.readTree(firstResponse).get("id"),
                objectMapper.readTree(repeatedResponse).get("id"));
        mockMvc.perform(get("/api/vehicles/{id}", objectMapper.readTree(firstResponse).get("id").asText()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brand").value("Honda"));
    }
}
