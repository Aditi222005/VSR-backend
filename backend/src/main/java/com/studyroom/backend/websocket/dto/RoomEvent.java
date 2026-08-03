package com.studyroom.backend.websocket.dto;

import java.time.LocalDateTime;

import com.studyroom.backend.util.RoomEventType;

public record RoomEvent(RoomEventType type, Long roomId, Long userId, String username, String message, LocalDateTime timestamp) {

}
