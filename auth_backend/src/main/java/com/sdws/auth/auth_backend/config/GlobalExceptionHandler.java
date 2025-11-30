package com.sdws.auth.auth_backend.config;

import com.sdws.auth.auth_backend.DTO.ErrorResponseDTO;
import com.sdws.auth.auth_backend.exceptions.ResourceNotFoundException;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Configuration
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> resourceNotFoundExceptionHandler(ResourceNotFoundException exception){
        System.out.println("Resource Not Found Exception Handler Executed");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDTO(exception.getMessage(), 404L, false));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> illegalArgumentExceptionHandler(IllegalArgumentException exception){
        System.out.println("Illegal Argument Exception Handler Executed");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDTO(exception.getMessage(), 404L, false));
    }
}
