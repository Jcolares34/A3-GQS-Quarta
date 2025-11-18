package com.example.demo.api.controller;

import com.example.demo.api.model.Address;
import com.example.demo.api.model.User;
import com.example.demo.api.model.ErrorResponse;
import com.example.demo.service.AddressService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {

    private final UserService userService;
    private final AddressService addressService;

    @Autowired
    public UserController(UserService userService, AddressService addressService) {
        this.userService = userService;
        this.addressService = addressService;
    }

    @GetMapping("/user")
    public ResponseEntity<?> getUser(@RequestParam Integer id){
        Optional<User> user = userService.getUser(id);
        if (user.isPresent()) {
            User u = user.get();
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(u);
        } else {
            ErrorResponse err = new ErrorResponse("User not found", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(err);
        }
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/user/address")
    public ResponseEntity<?> getUserAddress(@RequestParam Integer userId) {
        Optional<Address> address = addressService.getAddressByUserId(userId);
        if (address.isPresent()) {
            return ResponseEntity.ok(address.get());
        } else {
            ErrorResponse err = new ErrorResponse("Endereço não encontrado para o usuário " + userId, userId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(err);
        }
    }

    @GetMapping("/user/complete")
    public ResponseEntity<?> getUserWithAddress(@RequestParam Integer id) {
        Optional<User> userOpt = userService.getUser(id);
        if (!userOpt.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Usuário não encontrado", id));
        }

        User user = userOpt.get();
        Optional<Address> addressOpt = addressService.getAddressByUserId(id);

        var response = new java.util.HashMap<String, Object>();
        response.put("user", user);
        response.put("address", addressOpt.orElse(null));

        return ResponseEntity.ok(response);
    }
}
