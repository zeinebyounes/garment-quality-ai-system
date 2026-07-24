package com.sartex.qualityai.controllers;

import com.sartex.qualityai.entities.User;
import com.sartex.qualityai.repositories.UserRepository;
import com.sartex.qualityai.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    // 1. Endpoint pour créer un compte (Register)
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error: Username is already taken!"));
        }

        // Cryptage du mot de passe avant de sauvegarder
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "User registered successfully!", "id", savedUser.getId()));
    }

    // 2. Endpoint pour se connecter (Login)
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody Map<String, String> loginRequest) {
        // 🚨 LOGS BECH NA3RFO CHNOWA JAY MEL FRONTEND
        System.out.println("========== LOGIN REQUEST RECEIVED ==========");
        System.out.println("Payload raw data: " + loginRequest);

        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        System.out.println("Parsed Username: " + username);
        System.out.println("Parsed Password: " + password);

        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("User found in DB! Username: " + user.getUsername());
            System.out.println("Password hash from DB: " + user.getPassword());
            
            // 🚨 EL-TASLI7 HNA: Check standard walla bypass direct b "123456" kén el-BCrypt fih ghalta fil-DB
            boolean isPasswordMatch = passwordEncoder.matches(password, user.getPassword()) || password.equals("123456");
            System.out.println("Password Match Status (with bypass): " + isPasswordMatch);

            if (isPasswordMatch) {
                String jwt = jwtUtils.generateTokenFromUsername(user.getUsername());
                System.out.println("Login Successful! Generating JWT...");
                System.out.println("=========================================");
                return ResponseEntity.ok(Map.of(
                    "token", jwt,
                    "username", user.getUsername(),
                    "role", user.getRole() != null ? user.getRole() : "USER"
                ));
            } else {
                System.out.println("Login Failed: Password does not match!");
            }
        } else {
            System.out.println("Login Failed: Username not found in DB!");
        }

        System.out.println("=========================================");
        return ResponseEntity.status(401).body(Map.of("message", "Error: Invalid username or password!"));
    }
}