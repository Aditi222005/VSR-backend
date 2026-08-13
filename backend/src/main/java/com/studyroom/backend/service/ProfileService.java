package com.studyroom.backend.service;

import org.springframework.stereotype.Service;

import com.studyroom.backend.dto.ProfileResponse;
import com.studyroom.backend.dto.UpdateProfileRequest;
import com.studyroom.backend.entity.User;
import com.studyroom.backend.repository.UserRepository;

@Service
public class ProfileService {

    private final UserRepository userRepository;

    public ProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ProfileResponse getProfile(String principalName) {

        User user = userRepository
                .findByUsernameOrEmail(
                        principalName,
                        principalName
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Authenticated user not found: "
                                        + principalName
                        )
                );

        return convertToResponse(user);
    }

    public ProfileResponse updateProfile(
            String principalName,
            UpdateProfileRequest request) {

        User user = userRepository
                .findByUsernameOrEmail(
                        principalName,
                        principalName
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Authenticated user not found: "
                                        + principalName
                        )
                );

        // =========================
        // Basic Information
        // =========================

        if (request.name() != null
                && !request.name().isBlank()) {

            user.setName(request.name());
        }

        if (request.username() != null
                && !request.username().isBlank()
                && !request.username()
                        .equals(user.getUsername())) {

            if (userRepository.existsByUsername(
                    request.username())) {

                throw new RuntimeException(
                        "Username already exists: "
                                + request.username()
                );
            }

            user.setUsername(request.username());
        }

        if (request.mobile() != null
                && !request.mobile().isBlank()
                && !request.mobile()
                        .equals(user.getMobile())) {

            if (userRepository.existsByMobile(
                    request.mobile())) {

                throw new RuntimeException(
                        "Mobile number already exists: "
                                + request.mobile()
                );
            }

            user.setMobile(request.mobile());
        }

        // =========================
        // Academic Background
        // =========================

        if (request.background() != null) {

            user.setBackground(
                    request.background()
            );
        }

        if (request.educationLevel() != null) {

            user.setEducationLevel(
                    request.educationLevel()
            );
        }

        if (request.course() != null) {

            user.setCourse(
                    request.course()
            );
        }

        if (request.specialization() != null) {

            user.setSpecialization(
                    request.specialization()
            );
        }

        if (request.collegeOrInstitute() != null) {

            user.setCollegeOrInstitute(
                    request.collegeOrInstitute()
            );
        }

        if (request.yearOfStudy() != null) {

            if (request.yearOfStudy() < 1) {

                throw new RuntimeException(
                        "Year of study must be greater than 0"
                );
            }

            user.setYearOfStudy(
                    request.yearOfStudy()
            );
        }

        // =========================
        // Study Goal
        // =========================

        if (request.goal() != null) {

            user.setGoal(
                    request.goal()
            );
        }

        if (request.exam() != null) {

            user.setExam(
                    request.exam()
            );
        }

        if (request.targetYear() != null) {

            if (request.targetYear() < 2026) {

                throw new RuntimeException(
                        "Invalid target year"
                );
            }

            user.setTargetYear(
                    request.targetYear()
            );
        }

        // =========================
        // Study Preference
        // =========================

        if (request.studyPreference() != null) {

            user.setStudyPreference(
                    request.studyPreference()
            );
        }

        User savedUser =
                userRepository.save(user);

        return convertToResponse(savedUser);
    }

    private ProfileResponse convertToResponse(
            User user) {

        return new ProfileResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getMobile(),
                user.getRole(),
                user.getStudyPreference(),
                user.getProvider(),
                user.getBackground(),
                user.getEducationLevel(),
                user.getCourse(),
                user.getSpecialization(),
                user.getCollegeOrInstitute(),
                user.getYearOfStudy(),
                user.getGoal(),
                user.getExam(),
                user.getTargetYear(),
                user.getCreatedAt()
        );
    }
}