package com.blog.blogapi.repository;

import com.blog.blogapi.model.Article;
import com.blog.blogapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Accès à la base de données pour les articles.
 * Spring génère automatiquement les requêtes.
 */
public interface ArticleRepository extends JpaRepository<Article, Long> {

    // Récupérer tous les articles d'un auteur
    List<Article> findByAuthor(User author);

    // Récupérer par catégorie
    List<Article> findByCategoryId(Long categoryId);
}
