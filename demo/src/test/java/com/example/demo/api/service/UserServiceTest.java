package com.example.demo.api.service;

import com.example.demo.api.controller.UserController;
import com.example.demo.api.controller.UserControllerTest;
import com.example.demo.api.model.User;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private User mockUser;

    @BeforeEach
    void setup() {
        mockUser = new User(10, "Bruno", 25, "bruno@mail.com");
    }

    @Test
    void deveRetornarUsuarioQuandoExistir() {
        when(userService.getUser(10)).thenReturn(Optional.of(mockUser));

        User result = userController.getUser(10);

        assertNotNull(result);
        assertEquals("Bruno", result.getName());
        verify(userService).getUser(10);
    }

    @Test
    void deveRetornarNullQuandoUsuarioNaoExistir() {
        when(userService.getUser(99)).thenReturn(Optional.empty());

        User result = userController.getUser(99);

        assertNull(result);
        verify(userService).getUser(99);
    }
}
