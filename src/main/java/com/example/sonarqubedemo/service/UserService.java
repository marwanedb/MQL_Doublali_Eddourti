package com.example.sonarqubedemo.service;

import com.example.sonarqubedemo.model.User;
import com.example.sonarqubedemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * UserService - FIXED VERSION
 * 
 * All bugs and code smells have been fixed:
 * - Removed hardcoded credentials (use environment variables)
 * - Added null checks to prevent NullPointerException
 * - Proper resource management with try-with-resources
 * - Removed duplicated code (extracted to common method)
 * - Removed command injection vulnerability
 * - Added proper exception handling
 * - Replaced magic numbers with named constants
 * - Removed unused parameters
 */
@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    // FIXED: Using named constants instead of magic numbers
    private static final double LEVEL_1_DISCOUNT = 0.95; // 5% discount
    private static final double LEVEL_2_DISCOUNT = 0.90; // 10% discount
    private static final double LEVEL_3_DISCOUNT = 0.85; // 15% discount
    private static final double LEVEL_4_DISCOUNT = 0.75; // 25% discount

    // FIXED: Credentials loaded from environment/config instead of hardcoded
    @Value("${app.db.username:default_user}")
    private String dbUser;

    @Value("${app.db.password:}")
    private String dbPassword;

    @Autowired
    private UserRepository userRepository;

    /**
     * FIXED: Added null check to prevent NullPointerException
     */
    public String getUserEmail(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isPresent()) {
            return userOptional.get().getEmail();
        }
        return null; // Or throw a custom exception
    }

    /**
     * FIXED:
     * - Using try-with-resources for proper resource management
     * - Proper exception logging instead of empty catch
     */
    public void exportUserData(String filename) {
        List<User> users = userRepository.findAll();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (User user : users) {
                writer.write(user.getUsername());
                writer.newLine();
            }
            logger.info("User data exported successfully to {}", filename);
        } catch (IOException e) {
            logger.error("Failed to export user data: {}", e.getMessage(), e);
        }
    }

    /**
     * FIXED: Removed duplicated code - using a common method
     */
    public void processUserTypeA(User user) {
        processUser(user, "TypeA");
    }

    public void processUserTypeB(User user) {
        processUser(user, "TypeB");
    }

    /**
     * Common method to process users (eliminates code duplication)
     */
    private void processUser(User user, String type) {
        if (user == null) {
            logger.warn("Cannot process null user");
            return;
        }

        logger.info("Processing {} user: {}", type, user.getUsername());
        logger.info("Email: {}", user.getEmail());
        logger.info("ID: {}", user.getId());

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            // FIXED: Restoring interrupted status
            Thread.currentThread().interrupt();
            logger.warn("Thread was interrupted during user processing");
        }

        logger.info("User processed successfully");
    }

    /**
     * FIXED: Removed command injection vulnerability
     * Now uses safe file operations instead of Runtime.exec()
     */
    public void backupDatabase(String filename) {
        // Validate filename to prevent path traversal
        if (filename == null || filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
            logger.error("Invalid filename for backup: {}", filename);
            return;
        }

        // Safe backup implementation using application-level export
        List<User> users = userRepository.findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename + ".backup"))) {
            for (User user : users) {
                writer.write(String.format("%d,%s,%s%n",
                        user.getId(),
                        user.getUsername(),
                        user.getEmail()));
            }
            logger.info("Database backup created: {}", filename);
        } catch (IOException e) {
            logger.error("Backup failed: {}", e.getMessage(), e);
        }
    }

    /**
     * FIXED: Using .equals() instead of == for String comparison
     */
    public boolean checkUsername(String username) {
        String expected = "admin";
        return expected.equals(username); // FIXED: Proper string comparison
    }

    /**
     * FIXED: Using named constants instead of magic numbers
     */
    public double calculateDiscount(double price, int userLevel) {
        return switch (userLevel) {
            case 1 -> price * LEVEL_1_DISCOUNT;
            case 2 -> price * LEVEL_2_DISCOUNT;
            case 3 -> price * LEVEL_3_DISCOUNT;
            case 4 -> price * LEVEL_4_DISCOUNT;
            default -> price;
        };
    }

    /**
     * FIXED: Removed unused parameter
     */
    public void logActivity(String message, int level) {
        logger.info("[Level {}] {}", level, message);
    }

    /**
     * FIXED: Added array bounds check
     */
    public User getFirstUser(User[] users) {
        if (users == null || users.length == 0) {
            return null; // Safe return instead of ArrayIndexOutOfBoundsException
        }
        return users[0];
    }

    /**
     * FIXED: Returns empty list instead of null
     */
    public List<User> getAllUsers() {
        try {
            return userRepository.findAll();
        } catch (Exception e) {
            logger.error("Error fetching users: {}", e.getMessage(), e);
            return Collections.emptyList(); // Return empty list, not null
        }
    }
}
