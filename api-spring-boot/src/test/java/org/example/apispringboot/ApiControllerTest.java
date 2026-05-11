package org.example.apispringboot;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ApiController.class)
@AutoConfigureMockMvc
class ApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testEtudiants() throws Exception {
        mockMvc.perform(get("/api/etudiants"))
                .andExpect(status().isOk());
    }

    @Test
    void testDepartements() throws Exception {
        mockMvc.perform(get("/api/departements"))
                .andExpect(status().isOk());
    }
}