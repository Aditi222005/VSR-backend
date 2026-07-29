package com.studyroom.backend.dto;

import java.time.LocalDateTime;

public record JoinRoomResponse(
        Long roomId,
        String roomName,
        Long userId,
        String username,
        LocalDateTime joinedAt,
        boolean active
) {
}