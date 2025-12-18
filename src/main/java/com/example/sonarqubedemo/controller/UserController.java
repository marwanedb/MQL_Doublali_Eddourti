package com.example.sonarqubedemo.controller;

import com.example.sonarqubedemo.model.User;
import com.example.sonarqubedemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UserController - Contains additional bugs for SonarQube:
 * 
 * SECURITY:
 * - Logging sensitive data (passwords)
 * 
 * CODE SMELLS:
 * - TODO comments left in code
 * - Returning null instead of empty collection
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // CODE SMELL: TODO comment left in production code
    // TODO: Add authentication later

    @GetMapping("/{id}/email")
    public String getUserEmail(@PathVariable Long id) {
        return userService.getUserEmail(id);
    }

    // ==========================================
    // SECURITY VULNERABILITY: Logging password in plain text!
    // ==========================================
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        // SECURITY BUG: Never log passwords!
        System.out.println("Login attempt: " + username + " with password: " + password);
        return "Login successful";
    }

    // ==========================================
    // CODE SMELL: Returning null instead of empty list
    // ==========================================
    @GetMapping("/all")
    public List<User> getAllUsers() {
        List<User> users = null; // CODE SMELL: Should initialize to empty list
        try {
            // Some logic here
        } catch (Exception e) {
            // CODE SMELL: Generic exception catch
            return null; // BUG: Returning null instead of empty list
        }
        return users;
    }

    @PostMapping("/backup")
    public String backupData(@RequestParam String filename) {
        userService.backupDatabase(filename);
        return "Backup created";
    }
}
