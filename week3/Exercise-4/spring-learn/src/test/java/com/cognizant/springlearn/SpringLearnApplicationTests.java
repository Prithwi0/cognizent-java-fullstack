package com.cognizant.springlearn;

import com.cognizant.springlearn.controller.CountryController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SpringLearnApplicationTests {

    @Autowired
    private CountryController countryController;

    @Autowired
    private MockMvc mvc;

    @Test
    void contextLoads() {
        assert countryController != null;
    }

    @Test
    void testGetAllCountries() throws Exception {
        mvc.perform(get("/countries"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    void testGetCountryByCode() throws Exception {
        mvc.perform(get("/countries/IN"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("IN")))
                .andExpect(jsonPath("$.name", is("India")));
    }

    @Test
    void testAddCountry() throws Exception {
        mvc.perform(post("/countries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"CA\",\"name\":\"Canada\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("CA")))
                .andExpect(jsonPath("$.name", is("Canada")));
    }

    @Test
    void testUpdateCountry() throws Exception {
        mvc.perform(put("/countries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"IN\",\"name\":\"Bharat\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("IN")))
                .andExpect(jsonPath("$.name", is("Bharat")));
    }

    @Test
    void testDeleteCountry() throws Exception {
        mvc.perform(delete("/countries/UK"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testInvalidCountryCodeValidation() throws Exception {
        mvc.perform(post("/countries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"I\",\"name\":\"India\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors[0]", is("Country code should be 2 characters")));
    }
}
