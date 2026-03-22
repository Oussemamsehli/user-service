package tn.esprit.user_service.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.user_service.dto.SessionDTO;
import tn.esprit.user_service.dto.UserDTO;
import tn.esprit.user_service.entities.Role;
import tn.esprit.user_service.entities.User;
import tn.esprit.user_service.services.IUserService;

import java.util.List;

@Tag(name = "Gestion des Utilisateurs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final IUserService userService;

    // ===== CRUD =====

    @Operation(description = "Ajouter un utilisateur")
    @PostMapping("/add")
    public UserDTO addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @Operation(description = "Récupérer tous les utilisateurs")
    @GetMapping("/retrieve-all")
    public List<UserDTO> getAllUsers() {
        return userService.retrieveAllUsers();
    }

    @Operation(description = "Récupérer un utilisateur par ID")
    @GetMapping("/retrieve/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        return userService.retrieveUser(id);
    }

    @Operation(description = "Modifier un utilisateur")
    @PutMapping("/update")
    public UserDTO updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }

    @Operation(description = "Supprimer un utilisateur")
    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // ===== FONCTIONS AVANCÉES =====

    @Operation(description = "Récupérer les utilisateurs par rôle")
    @GetMapping("/by-role/{role}")
    public List<UserDTO> getUsersByRole(@PathVariable Role role) {
        return userService.getUsersByRole(role);
    }

    @Operation(description = "Activer un compte utilisateur")
    @PutMapping("/activate/{id}")
    public void activateUser(@PathVariable Long id) {
        userService.activateUser(id);
    }

    @Operation(description = "Désactiver un compte utilisateur")
    @PutMapping("/deactivate/{id}")
    public void deactivateUser(@PathVariable Long id) {
        userService.deactivateUser(id);
    }

    @Operation(description = "Récupérer les sessions actives d'un utilisateur")
    @GetMapping("/sessions/{userId}")
    public List<SessionDTO> getActiveSessions(@PathVariable Long userId) {
        return userService.getActiveSessionsByUser(userId);
    }
}