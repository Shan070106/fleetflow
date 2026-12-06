package com.example.fleetflow.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.fleetflow.dto.SignupRequestDTO;
import com.example.fleetflow.dto.UserCreateDTO;
import com.example.fleetflow.dto.UserResponseDTO;
import com.example.fleetflow.enums.Role;
import com.example.fleetflow.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class SignupController {
    
    private final UserService userService;

    public SignupController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> signup(
            @Valid @RequestBody SignupRequestDTO signupRequest
        )
    {
        UserCreateDTO userDto = new UserCreateDTO(
            signupRequest.getFullName(),
            signupRequest.getEmail(),
            signupRequest.getPassword(),
            Role.ADMIN
        );

        UserResponseDTO responseDTO =  userService.createUser(userDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
}
