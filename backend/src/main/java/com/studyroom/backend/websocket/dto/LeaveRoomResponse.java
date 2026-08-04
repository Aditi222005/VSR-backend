package com.studyroom.backend.websocket.dto;

public record LeaveRoomResponse( Long roomId,

        String roomName,

        Long userId,

        String username,

        boolean active) {

}
