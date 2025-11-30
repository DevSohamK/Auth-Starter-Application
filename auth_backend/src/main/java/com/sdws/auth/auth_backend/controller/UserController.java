package com.sdws.auth.auth_backend.controller;

import com.sdws.auth.auth_backend.DTO.UserDTO;
import com.sdws.auth.auth_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("api/v1/user")
    @AllArgsConstructor
    public class UserController {

        private UserService userService;

        @PostMapping("/create")
        public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO newUser){
            UserDTO createdUser =  userService.createUser(newUser);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(createdUser);
        }

        @GetMapping
        public ResponseEntity<?> getAllUsers(){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(userService.findAllUsers());
        }

        @GetMapping("/findUser/{userEmail}")
        public ResponseEntity<UserDTO> fetchUserByEmail(@PathVariable("userEmail") String email){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(userService.getUserByEmail(email));
        }

        @DeleteMapping("/deleteUser/{userId}")
        public ResponseEntity<?> deleteUserById(@PathVariable("userId") Long userId){
            userService.deleteUser(userId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body("User Deleted SuccessFully");
        }

        @PutMapping("/updateUser/{userId}")
        public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO updatedUser, @PathVariable("userId") Long userId){
            UserDTO updateUser =  userService.updateUser(updatedUser, userId);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(updateUser);
        }
    }
