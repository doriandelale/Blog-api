package com.blog.blogapi.controller;

import com.blog.blogapi.model.Comment;
import com.blog.blogapi.repository.CommentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    private final CommentRepository commentRepository;

    public CommentController(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    /**
     * GET /api/comments
     * Tous les commentaires
     */
    @GetMapping
    public List<Comment> getAll() {
        return commentRepository.findAll();
    }

    /**
     * GET /api/comments/{id}
     * Un commentaire par id
     */
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getById(@PathVariable Long id) {
        Optional<Comment> comment = commentRepository.findById(id);
        return comment.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * GET /api/comments/article/{articleId}
     * Tous les commentaires d'un article
     */
    @GetMapping("/article/{articleId}")
    public List<Comment> getByArticle(@PathVariable Long articleId) {
        return commentRepository.findByArticleId(articleId);
    }

    /**
     * POST /api/comments
     * Créer un commentaire
     * Body JSON attendu :
     * {
     *   "content": "Mon commentaire",
     *   "article": { "id": 1 },
     *   "author": { "id": 2 }
     * }
     */
    @PostMapping
    public ResponseEntity<Comment> create(@RequestBody Comment comment) {
        Comment saved = commentRepository.save(comment);
        return ResponseEntity.ok(saved);
    }

    /**
     * DELETE /api/comments/{id}
     * Supprimer un commentaire
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!commentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        commentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
