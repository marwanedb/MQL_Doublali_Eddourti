package com.example.sonarqubedemo.service;

import com.example.sonarqubedemo.model.User;
import com.example.sonarqubedemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * UserService - Contains MANY intentional bugs for SonarQube to detect:
 * 
 * SECURITY ISSUES:
 * - Hardcoded credentials (Critical)
 * - Command injection vulnerability
 * 
 * BUGS:
 * - NullPointerException risks
 * - Resource leaks (unclosed connections/streams)
 * - String comparison with == instead of .equals()
 * 
 * CODE SMELLS:
 * - Empty catch blocks
 * - Duplicated code
 * - High cyclomatic complexity
 * - Magic numbers
 * - Unused parameters
 */
@Service
public class UserService {

    // ==========================================
    // SECURITY VULNERABILITY #1: Hardcoded credentials
    // SonarQube will flag this as a CRITICAL security issue
    // ==========================================
    private static final String DB_PASSWORD = "admin123";
    private static final String DB_USER = "admin";
    private static final String SECRET_KEY = "my-super-secret-key-12345";

    @Autowired
    private UserRepository userRepository;

    // ==========================================
    // BUG #1: NullPointerException - No null check
    // If user is not found, this will crash
    // ==========================================
    public String getUserEmail(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        return user.email; // BUG: Will throw NullPointerException if user is null!
    }

    // ==========================================
    // BUG #2: Resource leak - Connection never closed
    // CODE SMELL: Empty catch block
    // ==========================================
    public void exportUserData(String filename) {
        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mydb", DB_USER, DB_PASSWORD);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");

            FileWriter writer = new FileWriter(filename);
            while (rs.next()) {
                writer.write(rs.getString("username") + "\n");
            }
            // BUG: writer, rs, stmt, conn are NEVER closed = Resource Leak!

        } catch (Exception e) {
            // CODE SMELL: Empty catch block - silently swallowing exceptions
        }
    }

    // ==========================================
    // CODE SMELL: Duplicated code (same as processUserTypeB)
    // ==========================================
    public void processUserTypeA(User user) {
        System.out.println("Processing user: " + user.username);
        System.out.println("Email: " + user.email);
        System.out.println("ID: " + user.id);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            // BUG: Not restoring interrupted status
        }
        System.out.println("User processed successfully");
    }

    // ==========================================
    // CODE SMELL: Duplicated code (copy of processUserTypeA)
    // ==========================================
    public void processUserTypeB(User user) {
        System.out.println("Processing user: " + user.username);
        System.out.println("Email: " + user.email);
        System.out.println("ID: " + user.id);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            // BUG: Not restoring interrupted status
        }
        System.out.println("User processed successfully");
    }

    // ==========================================
    // SECURITY VULNERABILITY #2: Command injection
    // User input is directly passed to Runtime.exec()
    // ==========================================
    public void backupDatabase(String filename) {
        try {
            // SECURITY BUG: User can inject malicious commands!
            Runtime.getRuntime().exec("mysqldump -u admin -p mydb > " + filename);
        } catch (IOException e) {
            System.out.println("Backup failed"); // CODE SMELL: Use logger instead
        }
    }

    // ==========================================
    // BUG #3: String comparison with == instead of .equals()
    // ==========================================
    public boolean checkUsername(String username) {
        String expected = "admin";
        return username == expected; // BUG: Should use .equals() for String comparison!
    }

    // ==========================================
    // CODE SMELL: Magic numbers (unexplained numeric values)
    // ==========================================
    public double calculateDiscount(double price, int userLevel) {
        if (userLevel == 1) {
            return price * 0.95; // Magic number: what does 0.95 mean?
        } else if (userLevel == 2) {
            return price * 0.90; // Magic number
        } else if (userLevel == 3) {
            return price * 0.85; // Magic number
        } else if (userLevel == 4) {
            return price * 0.75; // Magic number
        }
        return price;
    }

    // ==========================================
    // CODE SMELL: Unused parameter
    // ==========================================
    public void logActivity(String message, String unusedParameter, int level) {
        System.out.println("[" + level + "] " + message);
        // 'unusedParameter' is never used - this is a code smell!
    }

    // ==========================================
    // BUG #4: Array index out of bounds (no array length check)
    // ==========================================
    public User getFirstUser(User[] users) {
        return users[0]; // BUG: Will crash if array is empty!
    }
}
