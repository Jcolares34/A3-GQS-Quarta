package com.example.demo.api.service;

import com.example.demo.api.model.User;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService();
    }

    @Test
    void deveRetornarUsuarioQuandoExistir() {
        Optional<User> result = userService.getUser(1);

        assertTrue(result.isPresent());
        User user = result.get();
        assertEquals(1, user.getId());
        assertEquals("Ida", user.getName());
    }

    @Test
    void deveRetornarVazioQuandoUsuarioNaoExistir() {
        Optional<User> result = userService.getUser(99);

        assertFalse(result.isPresent());
    }
}
