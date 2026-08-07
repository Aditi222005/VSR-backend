package com.studyroom.backend.websocket.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import com.studyroom.backend.service.PomodoroService;
import com.studyroom.backend.websocket.dto.PomodoroState;
import com.studyroom.backend.websocket.service.WebSocketEventPublisher;

@Controller
public class PomodoroWebSocketController {

    private final PomodoroService pomodoroService;
    private final WebSocketEventPublisher eventPublisher;

    public PomodoroWebSocketController(
            PomodoroService pomodoroService,
            WebSocketEventPublisher eventPublisher) {

        this.pomodoroService = pomodoroService;
        this.eventPublisher = eventPublisher;
    }

    @MessageMapping("/pomodoro.start")
    public void start(Long roomId) {

        PomodoroState state = pomodoroService.start(roomId);

        eventPublisher.publishPomodoroState(state);
    }

    @MessageMapping("/pomodoro.pause")
    public void pause(Long roomId) {

        PomodoroState state = pomodoroService.pause(roomId);

        eventPublisher.publishPomodoroState(state);
    }

    @MessageMapping("/pomodoro.resume")
    public void resume(Long roomId) {

        PomodoroState state = pomodoroService.resume(roomId);

        eventPublisher.publishPomodoroState(state);
    }

    @MessageMapping("/pomodoro.reset")
    public void reset(Long roomId) {

        PomodoroState state = pomodoroService.reset(roomId);

        eventPublisher.publishPomodoroState(state);
    }

    @MessageMapping("/pomodoro.state")
    public void state(Long roomId) {

        PomodoroState state = pomodoroService.getState(roomId);

        eventPublisher.publishPomodoroState(state);
    }

    @MessageMapping("/pomodoro.next")
    public void next(Long roomId) {

        PomodoroState state = pomodoroService.nextPhase(roomId);

        eventPublisher.publishPomodoroState(state);
    }
}