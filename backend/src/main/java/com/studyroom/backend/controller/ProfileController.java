package com.studyroom.backend.controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.studyroom.backend.dto.ProfileResponse;
import com.studyroom.backend.dto.UpdateProfileRequest;
import com.studyroom.backend.service.ProfileService;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ResponseEntity<ProfileResponse> getProfile(
            Principal principal) {

        ProfileResponse response =
                profileService.getProfile(
                        principal.getName()
                );

        return ResponseEntity.ok(response);
    }

    @PutMapping
    public ResponseEntity<ProfileResponse> updateProfile(
            Principal principal,
            @RequestBody UpdateProfileRequest request) {

        ProfileResponse response =
                profileService.updateProfile(
                        principal.getName(),
                        request
                );

        return ResponseEntity.ok(response);
    }
}