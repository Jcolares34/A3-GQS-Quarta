package com.example.demo.api.controller;

import com.example.demo.api.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornarUsuarioJsonQuandoChamarEndpoint() throws Exception {
        mockMvc.perform(get("/user?id=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ida"))
                .andExpect(jsonPath("$.email").value("ida@mail.com"));
    }
}
