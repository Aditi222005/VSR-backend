package com.studyroom.backend.websocket.dto;

public record ChatMessageRequest(

        Long roomId,

        String message

) {}