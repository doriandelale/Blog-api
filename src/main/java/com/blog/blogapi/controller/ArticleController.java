package com.blog.blogapi.controller;

import com.blog.blogapi.model.Article;
import com.blog.blogapi.service.ArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * API REST pour gérer les articles.
 */
@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    /**
     * GET /api/articles
     * Récupère tous les articles
     */
    @GetMapping
    public List<Article> getAllArticles() {
        return articleService.getAllArticles();
    }

    /**
     * GET /api/articles/{id}
     * Récupère un article par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Article> getArticleById(@PathVariable Long id) {
        Optional<Article> article = articleService.getArticleById(id);
        return article.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * POST /api/articles
     * Crée un article
     */
    @PostMapping
    public ResponseEntity<Article> createArticle(@RequestBody Article article) {
        Article created = articleService.createArticle(article);
        return ResponseEntity.ok(created);
    }

    /**
     * PUT /api/articles/{id}
     * Met à jour un article
     */
    @PutMapping("/{id}")
    public ResponseEntity<Article> updateArticle(
            @PathVariable Long id,
            @RequestBody Article updatedArticle
    ) {
        Optional<Article> updated = articleService.updateArticle(id, updatedArticle);

        return updated.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/articles/{id}
     * Supprime un article
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET /api/articles/author/{userId}
     * Articles d'un auteur
     */
    @GetMapping("/author/{userId}")
    public List<Article> getByAuthor(@PathVariable Long userId) {
        return articleService.getArticlesByAuthorId(userId);
    }

    /**
     * GET /api/articles/category/{categoryId}
     * Articles d'une catégorie
     */
    @GetMapping("/category/{categoryId}")
    public List<Article> getByCategory(@PathVariable Long categoryId) {
        return articleService.getArticlesByCategoryId(categoryId);
    }
}
