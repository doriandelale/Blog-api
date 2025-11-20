package com.blog.blogapi.repository;

import com.blog.blogapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Accès à la table users via Spring Data JPA.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Recherche un utilisateur via son email
    Optional<User> findByEmail(String email);
}
