package tn.esprit.user_service.dto;

import lombok.*;
import tn.esprit.user_service.entities.Role;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String email;
    private Role role;
    private Boolean isVerified;
    private Boolean isActive;
}