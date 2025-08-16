package org.pavan.ecommercewebsite.authorizationServer.controllers;

import jakarta.validation.Valid;
import org.pavan.ecommercewebsite.authorizationServer.dtos.UserRegistrationRequest;
import org.pavan.ecommercewebsite.authorizationServer.entities.User;
import org.pavan.ecommercewebsite.authorizationServer.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationRequest request) {
        try {
            logger.info("Registering new user: {}", request.getUsername());

            if (userService.loadUserByUsername(request.getUsername()) != null) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Username already exists");
                error.put("message", "User with username '" + request.getUsername() + "' already exists");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
            }

            User user = userService.registerUser(
                    request.getUsername(),
                    request.getPassword(),
                    request.getRoles()
            );

            Map<String, Object> response = new HashMap<>();
            response.put("message", "User registered successfully");
            response.put("userId", user.getId());
            response.put("username", user.getUsername());
            response.put("roles", user.getRole());

            logger.info("User registered successfully: {}", user.getUsername());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            logger.error("Error registering user: {}", e.getMessage(), e);
            Map<String, String> error = new HashMap<>();
            error.put("error", "Registration failed");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/user/{username}")
    public ResponseEntity<?> getUserByUsername(@PathVariable String username) {
        try {
            return userService.findByUsername(username)
                    .map(user -> {
                        Map<String, Object> response = new HashMap<>();
                        response.put("id", user.getId());
                        response.put("username", user.getUsername());
                        response.put("roles", user.getRole());
                        response.put("enabled", user.isEnabled());
                        response.put("createdAt", user.getCreatedAt());
                        return ResponseEntity.ok(response);
                    })
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            logger.error("Error retrieving user: {}", e.getMessage(), e);
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to retrieve user");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
