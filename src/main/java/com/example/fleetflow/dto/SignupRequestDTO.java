package com.example.fleetflow.dto;

import jakarta.validation.constraints.*;

public class SignupRequestDTO {

    @NotBlank 
    private String fullName;

    @NotBlank 
    @Email
    private String email;

    @NotBlank 
    @Size(min=8)
    private String password;

    public SignupRequestDTO(String fullName, String email, String password) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    
    
}
