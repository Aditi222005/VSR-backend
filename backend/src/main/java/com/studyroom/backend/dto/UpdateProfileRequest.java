package com.studyroom.backend.dto;

import com.studyroom.backend.util.Background;

public record UpdateProfileRequest(
        String name,
        String username,
        String mobile,
        Background background,
        String educationLevel,
        String course,
        String specialization,
        String collegeOrInstitute,
        Integer yearOfStudy,
        String goal,
        String exam,
        Integer targetYear,
        String studyPreference) {
}