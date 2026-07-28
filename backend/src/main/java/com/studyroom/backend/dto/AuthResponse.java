package com.studyroom.backend.dto;

public record AuthResponse(
    String token,
    String name,
    String role
) {
}