package com.studyroom.backend.livekit.dto;

public record LiveKitTokenRequest(
        Long roomId,
        String roomName
) {}