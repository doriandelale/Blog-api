package com.blog.blogapi.repository;

import com.blog.blogapi.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Tous les commentaires d'un article
    List<Comment> findByArticleId(Long articleId);
}
