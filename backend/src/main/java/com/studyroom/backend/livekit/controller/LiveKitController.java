package com.studyroom.backend.livekit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.studyroom.backend.entity.Room;
import com.studyroom.backend.livekit.dto.LiveKitTokenRequest;
import com.studyroom.backend.livekit.dto.LiveKitTokenResponse;
import com.studyroom.backend.livekit.service.LiveKitTokenService;
import com.studyroom.backend.service.RoomMemberService;
import com.studyroom.backend.service.RoomService;

@RestController
@RequestMapping("/api/livekit")
public class LiveKitController {

    private final LiveKitTokenService kitTokenService;
    private final RoomService roomService;
    private final RoomMemberService roomMemberService;
  

    public LiveKitController(LiveKitTokenService kitTokenService, RoomService roomService,
			RoomMemberService roomMemberService) {
	
		this.kitTokenService = kitTokenService;
		this.roomService = roomService;
		this.roomMemberService = roomMemberService;
	}


    @PostMapping("/token")
    public ResponseEntity<LiveKitTokenResponse> generateToken(
            @RequestBody LiveKitTokenRequest request,
            Authentication authentication) {

        // Logged-in user
        String username = authentication.getName();

        // Find room
        Room room = roomService.getRoomEntity(request.roomId());

        // Check membership
        boolean isMember = roomMemberService.isUserActiveMember(
                request.roomId(),
                username);

        if (!isMember) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .build();
        }

        // Generate LiveKit token
        LiveKitTokenResponse response =
                kitTokenService.generateToken(
                        username,
                        room.getName());

        return ResponseEntity.ok(response);
    }
}