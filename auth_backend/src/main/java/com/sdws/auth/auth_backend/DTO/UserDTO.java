package com.sdws.auth.auth_backend.DTO;

import com.sdws.auth.auth_backend.entity.Role;
import com.sdws.auth.auth_backend.enums.Provider;
import lombok.*;


import java.time.Instant;

import java.util.Set;
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UserDTO {

    private Long id;
    private String email;
    private String name;
    private String password;
    private String profileImage;
    private Boolean isActive;
    private Instant createdAt;
    private Instant updatedAt;
    private Provider provider;
    private Set<Role> roles;


}
