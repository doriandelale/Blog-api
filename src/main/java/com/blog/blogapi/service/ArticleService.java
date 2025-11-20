package com.blog.blogapi.service;

import com.blog.blogapi.model.Article;
import com.blog.blogapi.model.User;
import com.blog.blogapi.repository.ArticleRepository;
import com.blog.blogapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Logique métier pour les articles.
 */
@Service
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;

    // Injection des repositories via le constructeur
    public ArticleService(ArticleRepository articleRepository,
                          UserRepository userRepository) {
        this.articleRepository = articleRepository;
        this.userRepository = userRepository;
    }

    /**
     * Récupère tous les articles.
     */
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    /**
     * Récupère un article par son id.
     */
    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    /**
     * Crée un nouvel article.
     * Pour l'instant, on suppose que l'objet Article
     * contient déjà un User dans author (ou au moins son id).
     */
    public Article createArticle(Article article) {
        return articleRepository.save(article);
    }

    /**
     * Met à jour un article existant.
     */
    public Optional<Article> updateArticle(Long id, Article updatedArticle) {
        return articleRepository.findById(id).map(existing -> {
            existing.setTitle(updatedArticle.getTitle());
            existing.setContent(updatedArticle.getContent());
            existing.setCategoryId(updatedArticle.getCategoryId());
            existing.setAuthor(updatedArticle.getAuthor());
            return articleRepository.save(existing);
        });
    }

    /**
     * Supprime un article par son id.
     */
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    /**
     * Récupère tous les articles d'un auteur donné.
     */
    public List<Article> getArticlesByAuthorId(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        return userOpt.map(articleRepository::findByAuthor)
                .orElseGet(List::of);
    }

    /**
     * Récupère tous les articles d'une catégorie.
     */
    public List<Article> getArticlesByCategoryId(Long categoryId) {
        return articleRepository.findByCategoryId(categoryId);
    }
}
