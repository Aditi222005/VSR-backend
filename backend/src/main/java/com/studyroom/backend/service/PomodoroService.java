package com.studyroom.backend.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.studyroom.backend.websocket.dto.PomodoroState;

@Service
public class PomodoroService {

    private static final int WORK_DURATION = 25 * 60;
    private static final int BREAK_DURATION = 5 * 60;
    private static final int LONG_BREAK_DURATION = 15 * 60;

    private final Map<Long, PomodoroState> roomTimers =
            new ConcurrentHashMap<>();

    public PomodoroState getState(Long roomId) {

        return roomTimers.computeIfAbsent(
                roomId,
                id -> new PomodoroState(
                        roomId,
                        "work",
                        false,
                        WORK_DURATION,
                        null,
                        0
                )
        );
    }

    public PomodoroState start(Long roomId) {

        PomodoroState current = getState(roomId);

        if (current.running()) {
            return current;
        }

        PomodoroState updated = new PomodoroState(
                roomId,
                current.phase(),
                true,
                current.remainingSeconds(),
                LocalDateTime.now(),
                current.cyclesComplete()
        );

        roomTimers.put(roomId, updated);

        return updated;
    }

    public PomodoroState pause(Long roomId) {

        PomodoroState current = getState(roomId);

        if (!current.running()) {
            return current;
        }

        long elapsed = Duration.between(
                current.startedAt(),
                LocalDateTime.now()
        ).getSeconds();

        int remaining = Math.max(
                0,
                current.remainingSeconds() - (int) elapsed
        );

        PomodoroState updated = new PomodoroState(
                roomId,
                current.phase(),
                false,
                remaining,
                null,
                current.cyclesComplete()
        );

        roomTimers.put(roomId, updated);

        return updated;
    }
    public PomodoroState resume(Long roomId) {

        PomodoroState current = getState(roomId);

        if (current.running()) {
            return current;
        }

        PomodoroState updated = new PomodoroState(
                roomId,
                current.phase(),
                true,
                current.remainingSeconds(),
                LocalDateTime.now(),
                current.cyclesComplete()
        );

        roomTimers.put(roomId, updated);

        return updated;
    }

    public PomodoroState reset(Long roomId) {

        PomodoroState current = getState(roomId);

        int duration = switch (current.phase()) {
            case "work" -> WORK_DURATION;
            case "break" -> BREAK_DURATION;
            default -> LONG_BREAK_DURATION;
        };

        PomodoroState updated = new PomodoroState(
                roomId,
                current.phase(),
                false,
                duration,
                null,
                current.cyclesComplete()
        );

        roomTimers.put(roomId, updated);

        return updated;
    }
    
    public PomodoroState nextPhase(Long roomId) {

        PomodoroState current = getState(roomId);

        String nextPhase;
        int cycles = current.cyclesComplete();

        if ("work".equals(current.phase())) {

            cycles++;

            if (cycles % 4 == 0) {
                nextPhase = "longBreak";
            } else {
                nextPhase = "break";
            }

        } else {

            nextPhase = "work";

        }

        int duration = switch (nextPhase) {
            case "work" -> WORK_DURATION;
            case "break" -> BREAK_DURATION;
            default -> LONG_BREAK_DURATION;
        };

        PomodoroState updated = new PomodoroState(
                roomId,
                nextPhase,
                false,
                duration,
                null,
                cycles
        );

        roomTimers.put(roomId, updated);

        return updated;
    }
}