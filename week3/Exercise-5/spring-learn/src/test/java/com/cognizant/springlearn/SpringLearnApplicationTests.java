package com.cognizant.springlearn;

import com.cognizant.springlearn.controller.CountryController;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Base64;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SpringLearnApplicationTests {

    @Autowired
    private CountryController countryController;

    @Autowired
    private MockMvc mvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void contextLoads() {
        assert countryController != null;
    }

    @Test
    void testUnauthorizedWithoutCredentials() throws Exception {
        mvc.perform(get("/countries"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testAuthenticateReturnsToken() throws Exception {
        String authHeader = "Basic " + Base64.getEncoder().encodeToString("user:pwd".getBytes());
        String response = mvc.perform(get("/authenticate")
                        .header("Authorization", authHeader)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode json = objectMapper.readTree(response);
        assert json.has("token");
        assert !json.get("token").asText().isBlank();
    }

    @Test
    void testCountriesWithJwtToken() throws Exception {
        String authHeader = "Basic " + Base64.getEncoder().encodeToString("user:pwd".getBytes());
        String response = mvc.perform(get("/authenticate")
                        .header("Authorization", authHeader)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String token = objectMapper.readTree(response).get("token").asText();

        mvc.perform(get("/countries")
                        .header("Authorization", "Bearer " + token)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").exists())
                .andExpect(jsonPath("$", org.hamcrest.Matchers.hasSize(4)));
    }
}
