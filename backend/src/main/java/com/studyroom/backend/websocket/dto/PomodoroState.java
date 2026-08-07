package com.studyroom.backend.websocket.dto;

import java.time.LocalDateTime;

public record PomodoroState(

        Long roomId,

        String phase,

        boolean running,

        int remainingSeconds,

        LocalDateTime startedAt,

        int cyclesComplete

) {
}