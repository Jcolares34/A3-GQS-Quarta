package com.example.demo.api.controller;

import com.example.demo.api.model.Address;
import com.example.demo.api.model.User;
import com.example.demo.service.AddressService;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @MockBean
    private AddressService addressService;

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

    @Test
    void deveListarTodosOsUsuarios() throws Exception {
        List<User> todosUsuarios = Arrays.asList(
                new User(1, "Ida", 32, "ida@mail.com"),
                new User(2, "Hans", 26, "hans@mail.com")
        );

        when(userService.getAllUsers()).thenReturn(todosUsuarios);

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Ida"))
                .andExpect(jsonPath("$[1].name").value("Hans"));
    }

    @Test
    void deveRetornarEnderecoDoUsuarioQuandoExistir() throws Exception {
        Address endereco = new Address(1, 1, "Rua das Flores, 123", "São Paulo", "SP", "01001-000");
        when(addressService.getAddressByUserId(1)).thenReturn(Optional.of(endereco));

        mockMvc.perform(get("/user/address")
                        .param("userId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("São Paulo"))
                .andExpect(jsonPath("$.street").value("Rua das Flores, 123"))
                .andExpect(jsonPath("$.zipCode").value("01001-000"));
    }

    @Test
    void deveRetornarNotFoundQuandoEnderecoNaoExistir() throws Exception {
        when(addressService.getAddressByUserId(999)).thenReturn(Optional.empty());

        mockMvc.perform(get("/user/address")
                        .param("userId", "999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Endereço não encontrado para o usuário 999"));
    }

    @Test
    void deveRetornarUsuarioCompletoComEndereco() throws Exception {
        User user = new User(3, "Lars", 45, "lars@mail.com");
        Address address = new Address(3, 3, "Rua do Comércio, 789", "Belo Horizonte", "MG", "30123-456");

        when(userService.getUser(3)).thenReturn(Optional.of(user));
        when(addressService.getAddressByUserId(3)).thenReturn(Optional.of(address));

        mockMvc.perform(get("/user/complete")
                        .param("id", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user.name").value("Lars"))
                .andExpect(jsonPath("$.user.age").value(45))
                .andExpect(jsonPath("$.address.city").value("Belo Horizonte"))
                .andExpect(jsonPath("$.address.zipCode").value("30123-456"));
    }

    @Test
    void deveRetornarUsuarioCompletoSemEnderecoQuandoNaoTiver() throws Exception {
        User user = new User(5, "Eva", 59, "eva@mail.com");

        when(userService.getUser(5)).thenReturn(Optional.of(user));
        when(addressService.getAddressByUserId(5)).thenReturn(Optional.empty());

        mockMvc.perform(get("/user/complete")
                        .param("id", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user.name").value("Eva"))
                .andExpect(jsonPath("$.address").isEmpty());
    }

    @Test
    void deveRetornarNotFoundQuandoUsuarioNaoExisteNaRotaCompleta() throws Exception {
        when(userService.getUser(999)).thenReturn(Optional.empty());

        mockMvc.perform(get("/user/complete")
                        .param("id", "999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Usuário não encontrado"));
    }
}