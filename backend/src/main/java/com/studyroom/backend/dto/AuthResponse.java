package com.studyroom.backend.dto;

import lombok.*;

@Getter @AllArgsConstructor
public class AuthResponse {
    private String token;
    private String name;
    private String role;
}