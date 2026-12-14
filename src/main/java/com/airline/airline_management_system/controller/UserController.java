package com.airline.airline_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.airline.airline_management_system.dto.LoginDTO;
import com.airline.airline_management_system.dto.UserDTO;
import com.airline.airline_management_system.entity.User;
import com.airline.airline_management_system.service.UserService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins =  "*")
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@Valid @RequestBody UserDTO dto) {
        return service.register(dto);
    }

    @GetMapping("/all")
    public List<User> getUsers() {
        return service.getAllUsers();
    }
    
    @PostMapping("/login")
    public User login(@Valid @RequestBody LoginDTO dto){
        return service.login(dto);
    }

}


