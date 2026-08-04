package com.studyroom.backend.service;

import com.studyroom.backend.dto.*;
import com.studyroom.backend.entity.User;
import com.studyroom.backend.repository.UserRepository;
import com.studyroom.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtUtil jwtUtil;

    public void register(RegisterRequest req) {

        if (userRepository.existsByEmail(req.email())) {
            throw new RuntimeException("Email already registered");
        }

        if (userRepository.existsByUsername(req.username())) {
            throw new RuntimeException("Username already taken");
        }
        if(userRepository.existsByMobile(req.mobile())) {
        	throw new RuntimeException("Mobile number already exists");
        }

        User user = new User();

        user.setName(req.name());
        user.setUsername(req.username());
        user.setEmail(req.email());
        user.setMobile(req.mobile());
        user.setPassword(passwordEncoder.encode(req.password()));

        userRepository.save(user);
    }
    public AuthResponse login(LoginRequest req) {

        User user = userRepository
                .findByUsernameOrEmail(
                        req.emailOrUsername(),
                        req.emailOrUsername()
                )
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.emailOrUsername(),
                        req.password()
                )
        );

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(
                token,
                user.getName(),
                user.getRole().name()
        );
    }
    
}