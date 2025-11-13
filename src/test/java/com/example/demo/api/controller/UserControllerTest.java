package com.example.demo.api.controller;

import com.example.demo.api.model.User;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Provide a Spring-managed mock so the WebMvc test context can autowire it into the controller
    @MockBean
    private UserService userService;

    @Test
    void deveRetornarUsuarioQuandoIdExiste() throws Exception {
        User expectedUser = new User(1, "Ida", 32, "ida@mail.com");
        when(userService.getUser(1)).thenReturn(Optional.of(expectedUser));

        mockMvc.perform(get("/user")
                        .param("id", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Ida"))
                .andExpect(jsonPath("$.age").value(32))
                .andExpect(jsonPath("$.email").value("ida@mail.com"));
    }

    @Test
    void deveRetornarVazioQuandoUsuarioNaoExistir() throws Exception {
        when(userService.getUser(anyInt())).thenReturn(Optional.empty());

        mockMvc.perform(get("/user")
                        .param("id", "999"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(jsonPath("$.error").value("User not found"))
                .andExpect(jsonPath("$.id").value(999));

    }
}