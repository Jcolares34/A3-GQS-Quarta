package com.example.demo.api.service;

import com.example.demo.api.model.Address;
import com.example.demo.service.AddressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class AddressServiceTest {

    private AddressService addressService;

    @BeforeEach
    void setUp() {
        addressService = new AddressService();
    }

    @Test
    @DisplayName("Deve retornar endereço quando userId existe")
    void deveRetornarEnderecoQuandoUserIdExiste() {
        Optional<Address> resultado = addressService.getAddressByUserId(3);

        assertThat(resultado).isPresent();
        Address address = resultado.get();
        assertThat(address.getUserId()).isEqualTo(3);
        assertThat(address.getCity()).isEqualTo("Belo Horizonte");
        assertThat(address.getStreet()).isEqualTo("Rua do Comércio, 789");
        assertThat(address.getState()).isEqualTo("MG");
        assertThat(address.getZipCode()).isEqualTo("30123-456");
    }

    @Test
    @DisplayName("Deve retornar Optional.empty quando userId não existe")
    void deveRetornarEmptyQuandoUserIdNaoExiste() {
        Optional<Address> resultado = addressService.getAddressByUserId(999);

        assertThat(resultado).isEmpty();
    }

    @Test
    @DisplayName("Deve retornar todos os endereços (lista com 5 itens)")
    void deveRetornarTodosOsEnderecos() {
        List<Address> todos = addressService.getAllAddresses();

        assertThat(todos)
                .hasSize(5)
                .extracting(Address::getCity)
                .containsExactlyInAnyOrder(
                        "São Paulo",
                        "Rio de Janeiro",
                        "Belo Horizonte",
                        "Curitiba",
                        "Florianópolis"
                );
    }

    @Test
    @DisplayName("A lista de endereços deve estar corretamente associada aos userIds")
    void deveTerAssociacaoCorretaEntreUserIdEAddress() {
        assertThat(addressService.getAddressByUserId(1)).hasValueSatisfying(a ->
                assertThat(a.getCity()).isEqualTo("São Paulo"));
        assertThat(addressService.getAddressByUserId(2)).hasValueSatisfying(a ->
                assertThat(a.getCity()).isEqualTo("Rio de Janeiro"));
        assertThat(addressService.getAddressByUserId(4)).hasValueSatisfying(a ->
                assertThat(a.getState()).isEqualTo("PR"));
    }

    @Test
    @DisplayName("Deve retornar a mesma instância da lista interna (sem cópia defensiva - comportamento atual)")
    void comportamentoAtualDaListaInterna() {
        List<Address> lista1 = addressService.getAllAddresses();
        List<Address> lista2 = addressService.getAllAddresses();

        assertThat(lista1).isSameAs(lista2);
    }
}