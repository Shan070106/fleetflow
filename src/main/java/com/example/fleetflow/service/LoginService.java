package com.example.fleetflow.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.fleetflow.dto.LoginRequestDTO;
import com.example.fleetflow.dto.LoginResponseDTO;
import com.example.fleetflow.enums.Role;

@Service
public class LoginService {

    private final AuthenticationManager authManager;
    private final JWTService jwtService;
    
    public LoginService(
        AuthenticationManager authManager,
        JWTService jwtService
    ) {
        this.authManager = authManager;
        this.jwtService = jwtService;
    }
    
    public LoginResponseDTO login(LoginRequestDTO loginRequest) {
        String email = loginRequest.getEmail();
        String password = loginRequest.getPassword();

        UsernamePasswordAuthenticationToken authenticationRequest 
            = new UsernamePasswordAuthenticationToken(email, password);

        Authentication authentication
             = authManager.authenticate(authenticationRequest);
       
        CustomUserDetails principal = (CustomUserDetails) authentication.getPrincipal();
        
        String username = principal.getUsername();
        Role role = principal.getRole();

        String token = jwtService.generateToken(principal);

        return new LoginResponseDTO(
                    token,
                    "bearer",
                    username,
                    role
                );
    }
}
