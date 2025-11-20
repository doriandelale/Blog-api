package com.blog.blogapi.service;

import com.blog.blogapi.model.Comment;
import com.blog.blogapi.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    // Récupérer tous les commentaires
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    // Récupérer un commentaire par ID
    public Optional<Comment> getComment(Long id) {
        return commentRepository.findById(id);
    }

    // Ajouter un commentaire
    public Comment createComment(Comment comment) {
        return commentRepository.save(comment);
    }

    // Supprimer un commentaire
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}
