package tn.esprit.user_service.scheduler;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tn.esprit.user_service.entities.User;
import tn.esprit.user_service.repositories.SessionRepository;
import tn.esprit.user_service.repositories.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserScheduler {

    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;

    // ===== TÂCHE 1 : Nettoyer les sessions expirées =====
    // S'exécute toutes les 60 secondes (fixedRate - cours 13)
    @Scheduled(fixedRate = 60000)
    @Transactional
    public void cleanExpiredSessions() {
        log.info("⏰ [SCHEDULER] Nettoyage des sessions expirées - {}", LocalDateTime.now());
        sessionRepository.deleteExpiredSessions(LocalDateTime.now());
        log.info("✅ [SCHEDULER] Sessions expirées supprimées");
    }

    // ===== TÂCHE 2 : Détecter les comptes suspects (IA) =====
    // S'exécute toutes les 5 minutes (cron - cours 13)
    // Un user avec + de 5 sessions actives = suspect → désactivation auto
    @Scheduled(cron = "0 */5 * * * *")
    @Transactional
    public void detectSuspiciousAccounts() {
        log.info("🔍 [IA DETECTION] Analyse des comptes suspects - {}", LocalDateTime.now());

        List<User> allUsers = userRepository.findAll();

        for (User user : allUsers) {
            Long activeSessions = sessionRepository.countActiveSessionsByUserId(user.getId());

            if (activeSessions > 5) {
                userRepository.deactivateUser(user.getId());
                log.warn("🚨 [IA ALERTE] Compte suspect détecté ! User ID: {} | Email: {} | Sessions actives: {} → COMPTE DÉSACTIVÉ",
                        user.getId(), user.getEmail(), activeSessions);
            }
        }

        log.info("✅ [IA DETECTION] Analyse terminée");
    }
}