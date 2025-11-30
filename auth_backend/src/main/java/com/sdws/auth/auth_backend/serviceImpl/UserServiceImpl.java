package com.sdws.auth.auth_backend.serviceImpl;

import com.sdws.auth.auth_backend.DTO.UserDTO;
import com.sdws.auth.auth_backend.entity.User;
import com.sdws.auth.auth_backend.exceptions.ResourceNotFoundException;
import com.sdws.auth.auth_backend.repositories.UserRepository;
import com.sdws.auth.auth_backend.services.UserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private ModelMapper modelMapper;

    @Override
    @Transactional
    public UserDTO createUser(UserDTO newUser) {
        if(validateUser(newUser)){
            User newUserInstance = modelMapper.map(newUser, User.class);
            User savedUser = userRepository.save(newUserInstance);
            return modelMapper.map(savedUser, UserDTO.class);
        }
        return null;
    }

    @Override
    public Iterable<UserDTO> findAllUsers() {
        return userRepository
                .findAll()
                .stream()
                .map((user) -> modelMapper.map(user, UserDTO.class))
                .toList();
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        User foundUser =  userRepository.findByEmail(email)
                                        .orElseThrow(() -> new ResourceNotFoundException("User with Email : " + email + "Not Found"));
        return modelMapper.map(foundUser, UserDTO.class);
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO, Long userId) {

        User existingUser =  userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with Email : " + userId + "Not Found"));

        if (userDTO.getName() != null) existingUser.setName(userDTO.getName());
        if (userDTO.getPassword() != null) existingUser.setPassword(userDTO.getPassword());
        if (userDTO.getProfileImage() != null) existingUser.setProfileImage(userDTO.getProfileImage());
        if (userDTO.getIsActive() != null) existingUser.setIsActive(userDTO.getIsActive());

        //TODO:1 UPDATE THE PASSWORD UPDATING LOGIC...
        //TODO:2 BEFORE UPDATING VALIDATE THE DTO LIKE THE FIELDS WHICH ARE UNIQUE SHOULD BE CHECKED WHETHER THEY ARE ALREADY EXISTING OR NOT...

        return modelMapper.map(userRepository.save(existingUser), UserDTO.class);
    }

    @Override
    public void deleteUser(Long userId) {
        User foundUser =  userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with Email : " + userId + "Not Found"));
        foundUser.setIsActive(false);
        userRepository.save(foundUser);


    }

    @Override
    public UserDTO getUserById(Long userId) {
        return null;
    }

    public Boolean validateUser(UserDTO newUser){
        if (newUser.getEmail() == null || newUser.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (newUser.getName() == null || newUser.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if (newUser.getPassword() == null || newUser.getPassword().isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        if (newUser.getProfileImage() == null || newUser.getProfileImage().isBlank()) {
            throw new IllegalArgumentException("Profile image is required");
        }
        return true;
    }
}
