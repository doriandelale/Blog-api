package com.blog.blogapi.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

/**
 * Représente la table "users" dans la base Supabase.
 */
@Entity
@Table(name = "users")
public class User {

    // id BIGINT PRIMARY KEY généré par la base
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // email VARCHAR(100) NOT NULL UNIQUE
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // password VARCHAR(255) NOT NULL
    @Column(nullable = false, length = 255)
    private String password;

    // username VARCHAR(50) NOT NULL
    @Column(nullable = false, length = 50)
    private String username;

    // role VARCHAR(20) DEFAULT 'USER'
    @Column(length = 20)
    private String role;

    // created_at TIMESTAMPTZ DEFAULT now()
    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    // =======================
    // Getters / Setters
    // =======================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
