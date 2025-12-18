package com.example.sonarqubedemo.util;

import java.security.MessageDigest;
import java.util.Base64;

/**
 * SecurityUtils - Contains security-related bugs:
 * 
 * SECURITY:
 * - Using weak MD5 hash algorithm
 * - Hardcoded encryption key
 * 
 * CODE SMELLS:
 * - Empty method body
 * - Commented out code
 */
public class SecurityUtils {

    // ==========================================
    // SECURITY: Hardcoded encryption key
    // ==========================================
    private static final String ENCRYPTION_KEY = "1234567890123456";

    // ==========================================
    // SECURITY: Using weak MD5 hash algorithm
    // MD5 is cryptographically broken and should not be used
    // ==========================================
    public static String hashPassword(String password) {
        try {
            // SECURITY BUG: MD5 is a weak hash algorithm!
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception e) {
            return password; // BUG: Returning plain password on error!
        }
    }

    // ==========================================
    // CODE SMELL: Empty method body
    // ==========================================
    public static void validateToken(String token) {
        // TODO: Implement token validation
    }

    // ==========================================
    // CODE SMELL: Commented out code (dead code)
    // BUG: No null check before calling methods
    // ==========================================
    public static boolean isValidEmail(String email) {
        // Old implementation:
        // if (email == null) return false;
        // if (!email.contains("@")) return false;
        // if (email.length() < 5) return false;
        // return true;

        // BUG: No null check - will throw NullPointerException!
        return email.contains("@");
    }
}
