package com.geniescale.dglobehaul.dto;


import com.geniescale.dglobehaul.model.AuditableEntity;
import com.geniescale.dglobehaul.model.Role;
import lombok.*;


import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Integer id;
    private String username;
    private String password;
    private String email;
    private String lastName;
    private String firstName;
    private boolean enabled;
    private boolean accountNonExpired ;
    private boolean accountNonLocked;
    private boolean credentialsNonExpired ;
    private Integer failedLoginAttempts;
    private LocalDateTime lockTime;
    private RoleDTO role;
}
