package com.studyroom.backend.livekit.dto;

public record LiveKitTokenResponse(
        String token,
        String url
) {}