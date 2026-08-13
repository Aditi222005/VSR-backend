package com.studyroom.backend.dto;

import java.time.LocalDateTime;

import com.studyroom.backend.util.Background;
import com.studyroom.backend.util.Role;

public record ProfileResponse(
        Long id,
        String name,
        String username,
        String email,
        String mobile,
        Role role,
        String studyPreference,
        String provider,
        Background background,
        String educationLevel,
        String course,
        String specialization,
        String collegeOrInstitute,
        Integer yearOfStudy,
        String goal,
        String exam,
        Integer targetYear,
        LocalDateTime createdAt) {
}