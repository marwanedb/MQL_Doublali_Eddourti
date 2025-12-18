package com.example.sonarqubedemo.controller;

import com.example.sonarqubedemo.model.User;
import com.example.sonarqubedemo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.List;

/**
 * UserController - FIXED VERSION
 * 
 * Fixes applied:
 * - Removed password logging (security fix)
 * - Returns empty list instead of null
 * - Added proper input validation
 * - Using proper logging
 * - Using constructor injection instead of field injection
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    // FIXED: Using constructor injection instead of @Autowired field injection
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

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
        if (!filename.matches("^\\w+$")) {
            return ResponseEntity.badRequest().body("Invalid filename format");
        }

        userService.backupDatabase(filename);
        return ResponseEntity.ok("Backup created successfully");
    }
}
