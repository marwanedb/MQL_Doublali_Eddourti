package com.example.sonarqubedemo.model;

import jakarta.persistence.*;

/**
 * User entity - Contains intentional CODE SMELLS:
 * 1. Public fields instead of private (violates encapsulation)
 * 2. Missing equals() and hashCode() methods
 * 3. No getters/setters
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id; // BUG: Should be private with getter/setter

    public String username; // BUG: Should be private with getter/setter

    public String password; // BUG: Should be private with getter/setter

    public String email; // BUG: Should be private with getter/setter

    // Missing: constructors, getters, setters, equals(), hashCode()
}
