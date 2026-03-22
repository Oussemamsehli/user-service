package tn.esprit.user_service.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionDTO {
    private Long id;
    private Long userId;
    private String ipAddress;
    private Boolean isActive;
    private LocalDateTime expiresAt;
}