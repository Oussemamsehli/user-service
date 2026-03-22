package tn.esprit.user_service.services;

import tn.esprit.user_service.dto.SessionDTO;
import tn.esprit.user_service.dto.UserDTO;
import tn.esprit.user_service.entities.Role;
import tn.esprit.user_service.entities.User;

import java.util.List;

public interface IUserService {
    UserDTO addUser(User user);
    List<UserDTO> retrieveAllUsers();
    UserDTO retrieveUser(Long id);
    UserDTO updateUser(User user);
    void deleteUser(Long id);

    // Fonctions avancées
    List<UserDTO> getUsersByRole(Role role);
    void activateUser(Long id);
    void deactivateUser(Long id);
    List<SessionDTO> getActiveSessionsByUser(Long userId);
}