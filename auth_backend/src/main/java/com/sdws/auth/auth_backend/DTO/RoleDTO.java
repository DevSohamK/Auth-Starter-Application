package com.sdws.auth.auth_backend.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data

public class RoleDTO {
    private Long id;
    private String name;
}
