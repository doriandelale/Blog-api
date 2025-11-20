package com.blog.blogapi.controller;

import com.blog.blogapi.model.User;
import com.blog.blogapi.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Expose l'API REST pour gérer les utilisateurs.
 * URL de base : /api/users
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // autorise les appels depuis le front (HTML/JS)
public class UserController {

    private final UserService userService;

    // Injection du service via le constructeur
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * GET /api/users
     * Récupère tous les utilisateurs.
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    /**
     * GET /api/users/{id}
     * Récupère un utilisateur par son id.
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)            // 200 OK + user
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404
    }

    /**
     * POST /api/users
     * Crée un nouvel utilisateur.
     * Le body JSON doit contenir : email, password, username, role (optionnel).
     */
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User created = userService.createUser(user);
        return ResponseEntity.ok(created);
    }

    /**
     * PUT /api/users/{id}
     * Met à jour un utilisateur existant.
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestBody User user) {
        return userService.updateUser(id, user)
                .map(ResponseEntity::ok)             // 200 OK + user mis à jour
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404 si id inconnu
    }

    /**
     * DELETE /api/users/{id}
     * Supprime un utilisateur.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();   // 204 No Content
    }
}
