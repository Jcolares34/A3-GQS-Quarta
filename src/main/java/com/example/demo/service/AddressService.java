package com.example.demo.service;

import com.example.demo.api.model.Address;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class AddressService {

    private List<Address> addresses;

    public AddressService() {
        addresses = new ArrayList<>();
        addresses.addAll(Arrays.asList(
                new Address(1, 1, "Rua das Flores, 123", "São Paulo", "SP", "01001-000"),
                new Address(2, 2, "Av. Brasil, 456", "Rio de Janeiro", "RJ", "20000-000"),
                new Address(3, 3, "Rua do Comércio, 789", "Belo Horizonte", "MG", "30123-456"),
                new Address(4, 4, "Praça da Liberdade, 50", "Curitiba", "PR", "80000-123"),
                new Address(5, 5, "Av. Beira Mar, 987", "Florianópolis", "SC", "88000-987")
        ));
    }

    public Optional<Address> getAddressByUserId(int userId) {
        return addresses.stream()
                .filter(a -> a.getUserId() == userId)
                .findFirst();
    }

    public List<Address> getAllAddresses() {
        return addresses;
    }
}
