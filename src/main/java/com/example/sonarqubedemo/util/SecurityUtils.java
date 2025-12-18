package com.example.sonarqubedemo.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * SecurityUtils - FIXED VERSION
 * 
 * Fixes applied:
 * - Using SHA-256 instead of weak MD5
 * - Added salt for password hashing
 * - Removed hardcoded encryption key
 * - Added null checks
 * - Removed empty methods
 * - Removed commented out code
 */
public class SecurityUtils {

    private static final Logger logger = LoggerFactory.getLogger(SecurityUtils.class);
    private static final SecureRandom secureRandom = new SecureRandom();

    // Private constructor to prevent instantiation
    private SecurityUtils() {
    }

    /**
     * FIXED: Using SHA-256 instead of weak MD5
     * Added salt for better security
     */
    public static String hashPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }

        try {
            // Generate a random salt
            byte[] salt = new byte[16];
            secureRandom.nextBytes(salt);

            // FIXED: Using SHA-256 instead of MD5
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hashedPassword = md.digest(password.getBytes());

            // Combine salt and hash for storage
            byte[] combined = new byte[salt.length + hashedPassword.length];
            System.arraycopy(salt, 0, combined, 0, salt.length);
            System.arraycopy(hashedPassword, 0, combined, salt.length, hashedPassword.length);

            return Base64.getEncoder().encodeToString(combined);
        } catch (NoSuchAlgorithmException e) {
            logger.error("SHA-256 algorithm not available", e);
            throw new SecurityException("Unable to hash password", e);
        }
    }

    /**
     * FIXED: Implemented token validation (was empty before)
     */
    public static boolean validateToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            return false;
        }

        // Basic token validation (in real app, would verify JWT signature, expiry,
        // etc.)
        return token.length() >= 20 && token.startsWith("token-");
    }

    /**
     * FIXED: Added null check before calling methods
     * Removed commented out code
     */
    public static boolean isValidEmail(String email) {
        // FIXED: Added null check
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        // Basic email validation
        return email.contains("@") &&
                email.contains(".") &&
                email.length() >= 5 &&
                email.indexOf("@") > 0 &&
                email.indexOf("@") < email.length() - 1;
    }

    /**
     * Generate a secure token
     */
    public static String generateToken() {
        byte[] tokenBytes = new byte[32];
        secureRandom.nextBytes(tokenBytes);
        return "token-" + Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
    }
}
