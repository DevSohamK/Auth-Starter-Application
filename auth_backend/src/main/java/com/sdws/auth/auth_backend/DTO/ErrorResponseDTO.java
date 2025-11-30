package com.sdws.auth.auth_backend.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class ErrorResponseDTO {
    private String message;
    private Long statusCode;
    private Boolean isSucess;
}
