package com.blog.blogapi.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

/**
 * Représente la table "articles" dans la base Supabase.
 */
@Entity
@Table(name = "articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    // Many articles -> one user (l'auteur)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User author;

    // On garde juste l'id de la catégorie pour l'instant
    @Column(name = "category_id")
    private Long categoryId;

    // ===========
    // Constructeurs
    // ===========

    public Article() {
    }

    public Article(String title, String content, User author, Long categoryId) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.categoryId = categoryId;
    }

    // ===========
    // Getters / Setters
    // ===========

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
