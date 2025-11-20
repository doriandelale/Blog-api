package com.blog.blogapi.service;

import com.blog.blogapi.model.User;
import com.blog.blogapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Contient la logique métier liée aux utilisateurs.
 * Le controller API utilisera ce service.
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    // Injection du repository via le constructeur
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Récupère tous les utilisateurs.
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Récupère un utilisateur par son id.
     */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /**
     * Crée un nouvel utilisateur.
     * (Pour l'instant, aucune validation ni hash du mot de passe)
     */
    public User createUser(User user) {
        // Ici plus tard on pourra ajouter :
        // - vérifier si email déjà utilisé
        // - hasher le mot de passe
        return userRepository.save(user);
    }

    /**
     * Met à jour un utilisateur existant.
     */
    public Optional<User> updateUser(Long id, User updatedUser) {
        return userRepository.findById(id).map(existing -> {
            existing.setEmail(updatedUser.getEmail());
            existing.setUsername(updatedUser.getUsername());
            existing.setPassword(updatedUser.getPassword());
            existing.setRole(updatedUser.getRole());
            return userRepository.save(existing);
        });
    }

    /**
     * Supprime un utilisateur par son id.
     */
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
