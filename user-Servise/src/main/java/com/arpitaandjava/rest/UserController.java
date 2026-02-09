package com.arpitaandjava.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arpitaandjava.entity.User;
import com.arpitaandjava.servise.UserServise;


@RestController
@RequestMapping("/users")
//@CrossOrigin(origins = "http://localhost:4200") // Angular port
public class UserController {

    @Autowired
    private UserServise service;

    // ✅ Register User
    @PostMapping
    public ResponseEntity<User> register(@RequestBody User user) {
        return ResponseEntity.status(201)
                .body(service.registerUser(user));
    }

    // ✅ Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(service.getUser(id));
    }

    // ✅ Get all users
    @GetMapping("/users/{id}")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(service.getAllUsers());
    }
}

