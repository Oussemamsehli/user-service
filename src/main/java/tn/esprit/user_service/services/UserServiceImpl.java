package tn.esprit.user_service.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tn.esprit.user_service.dto.SessionDTO;
import tn.esprit.user_service.dto.UserDTO;
import tn.esprit.user_service.entities.Role;
import tn.esprit.user_service.entities.Session;
import tn.esprit.user_service.entities.User;
import tn.esprit.user_service.repositories.SessionRepository;
import tn.esprit.user_service.repositories.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // ===== MAPPING MANUEL =====
    private UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setIsVerified(user.getIsVerified());
        dto.setIsActive(user.getIsActive());
        return dto;
    }

    private SessionDTO toSessionDTO(Session session) {
        SessionDTO dto = new SessionDTO();
        dto.setId(session.getId());
        dto.setUserId(session.getUser().getId());
        dto.setIpAddress(session.getIpAddress());
        dto.setIsActive(session.getIsActive());
        dto.setExpiresAt(session.getExpiresAt());
        return dto;
    }

    // ===== CRUD =====

    @Override
    public UserDTO addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User saved = userRepository.save(user);
        return toDTO(saved);
    }

    @Override
    public List<UserDTO> retrieveAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO retrieveUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return toDTO(user);
    }

    @Override
    public UserDTO updateUser(User user) {
        userRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + user.getId()));
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User updated = userRepository.save(user);
        return toDTO(updated);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ===== FONCTIONS AVANCÉES =====

    @Override
    public List<UserDTO> getUsersByRole(Role role) {
        return userRepository.findByRole(role)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void activateUser(Long id) {
        userRepository.activateUser(id);
    }

    @Override
    @Transactional
    public void deactivateUser(Long id) {
        userRepository.deactivateUser(id);
    }

    @Override
    public List<SessionDTO> getActiveSessionsByUser(Long userId) {
        return sessionRepository.findActiveSessionsByUserId(userId)
                .stream()
                .map(this::toSessionDTO)
                .collect(Collectors.toList());
    }
}