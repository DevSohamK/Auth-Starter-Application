package com.sdws.auth.auth_backend.services;

import com.sdws.auth.auth_backend.DTO.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserDTO newUser);
    Iterable<UserDTO> findAllUsers();
    UserDTO getUserByEmail(String email);
    UserDTO updateUser(UserDTO userDTO, Long userId);
    void deleteUser(Long userId);
    UserDTO getUserById(Long userId);
}
