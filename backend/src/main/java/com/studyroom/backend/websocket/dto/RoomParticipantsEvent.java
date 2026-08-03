package com.studyroom.backend.websocket.dto;

import java.util.List;

public record RoomParticipantsEvent(
        Long roomId,

        int participantCount,

        List<ParticipantDto> participants) {

}
