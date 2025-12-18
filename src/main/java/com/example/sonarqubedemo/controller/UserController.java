package com.example.sonarqubedemo.controller;

import com.example.sonarqubedemo.model.User;
import com.example.sonarqubedemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.List;

/**
 * UserController - FIXED VERSION
 * 
 * Fixes applied:
 * - Removed password logging (security fix)
 * - Removed TODO comments
 * - Returns empty list instead of null
 * - Added proper input validation
 * - Using proper logging
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping("/{id}/email")
    public ResponseEntity<String> getUserEmail(@PathVariable Long id) {
        String email = userService.getUserEmail(id);
        if (email == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(email);
    }

    /**
     * FIXED: No longer logging passwords (security vulnerability removed)
     */
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username, @RequestParam String password) {
        // FIXED: Only log username, NEVER log passwords
        logger.info("Login attempt for user: {}", username);

        // Validate credentials (simplified for demo)
        if (username != null && password != null && !username.isEmpty() && !password.isEmpty()) {
            return ResponseEntity.ok("Login successful");
        }
        return ResponseEntity.badRequest().body("Invalid credentials");
    }

    /**
     * FIXED: Returns empty list instead of null
     */
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok(users);
    }

    /**
     * FIXED: Added input validation for filename
     */
    @PostMapping("/backup")
    public ResponseEntity<String> backupData(@RequestParam String filename) {
        // Validate filename
        if (filename == null || filename.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Filename cannot be empty");
        }

        // Sanitize filename - only allow alphanumeric and underscores
        if (!filename.matches("^[a-zA-Z0-9_]+$")) {
            return ResponseEntity.badRequest().body("Invalid filename format");
        }

        userService.backupDatabase(filename);
        return ResponseEntity.ok("Backup created successfully");
    }
}
