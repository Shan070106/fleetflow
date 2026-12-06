package com.example.fleetflow.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.fleetflow.dto.LoginRequestDTO;
import com.example.fleetflow.dto.LoginResponseDTO;
import com.example.fleetflow.service.LoginService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/auth")
public class LoginController {
    
    private LoginService service;

    public LoginController(LoginService service){
        this.service = service;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
       @Valid @RequestBody LoginRequestDTO loginRequest
    ){
        LoginResponseDTO loginResponse = service.login(loginRequest);

        return ResponseEntity.ok(loginResponse);
    }
}
