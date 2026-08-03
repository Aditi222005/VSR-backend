package com.studyroom.backend.websocket.dto;

import java.time.LocalDateTime;

public record ChatMessageResponse(

        Long roomId,

        Long userId,

        String username,

        String message,

        LocalDateTime timestamp

) {}