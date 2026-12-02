package com.example.fleetflow.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.fleetflow.entity.User;
import com.example.fleetflow.repository.UserRepository;

@Service 
public class CustomUserDetailsService implements UserDetailsService{
    private final UserRepository userRepository;
     
    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    
    @Override
    public UserDetails loadUserByUsername(String email){
        User user = userRepository.findByEmail(email)
                    .orElseThrow(
                        () -> new UsernameNotFoundException("user email not found during authentication")
                    );  

        return new CustomUserDetails(user);
    }
}
