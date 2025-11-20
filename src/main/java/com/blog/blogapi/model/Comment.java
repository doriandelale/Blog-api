package com.blog.blogapi.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

/**
 * Représente la table "comments" dans la base Supabase.
 */
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    // Many comments -> one article
    @ManyToOne
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    // Many comments -> one user (l'auteur)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User author;

    // ===========
    // Constructeurs
    // ===========

    public Comment() {
    }

    public Comment(String content, Article article, User author) {
        this.content = content;
        this.article = article;
        this.author = author;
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

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }
}
