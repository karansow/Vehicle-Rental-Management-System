package com.vehicle_rental.controller;

import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.vehicle_rental.entity.User;
import com.vehicle_rental.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

@Autowired
private UserRepository userRepository;

private BCryptPasswordEncoder passwordEncoder =
        new BCryptPasswordEncoder();

// REGISTER
@PostMapping("/register")
public ResponseEntity<?> registerUser(@RequestBody User user) {

    if (userRepository.existsByUsername(user.getUsername())) {
        return ResponseEntity.badRequest()
                .body("Username already exists");
    }

    if (userRepository.existsByEmail(user.getEmail())) {
        return ResponseEntity.badRequest()
                .body("Email already exists");
    }

    user.setPassword(passwordEncoder.encode(user.getPassword()));
    user.setRole("CUSTOMER");
    user.setEnabled(true);

    User savedUser = userRepository.save(user);

    Map<String, Object> response = new HashMap<>();
    response.put("message", "Registration successful");
    response.put("id", savedUser.getId());
    response.put("username", savedUser.getUsername());
    response.put("email", savedUser.getEmail());

    return ResponseEntity.ok(response);
}

// LOGIN
@PostMapping("/login")
public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {
    System.out.println("LOGIN API HIT");
    String username = loginData.get("username");
    String password = loginData.get("password");

    User user = userRepository.findByUsername(username)
            .orElse(null);
    
    System.out.println("Username received: " + username);
    System.out.println("User found: " + (user != null));
    if (user == null) {
        return ResponseEntity.status(401)
                .body("Invalid username or password");
    }

    if (!Boolean.TRUE.equals(user.getEnabled())) {
        return ResponseEntity.status(403)
                .body("Account is disabled");
    }

    if (!passwordEncoder.matches(password, user.getPassword())) {
        return ResponseEntity.status(401)
                .body("Invalid username or password");
    }

    Map<String, Object> response = new HashMap<>();
    response.put("message", "Login successful");
    response.put("id", user.getId());
    response.put("username", user.getUsername());
    response.put("role", user.getRole());

    return ResponseEntity.ok(response);
}

}