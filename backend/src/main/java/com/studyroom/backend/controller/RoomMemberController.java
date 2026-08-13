package com.studyroom.backend.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studyroom.backend.dto.JoinRoomResponse;

import com.studyroom.backend.service.RoomMemberService;
import com.studyroom.backend.websocket.dto.LeaveRoomResponse;

@RestController
@RequestMapping("/api/rooms")
public class RoomMemberController {

    private final RoomMemberService roomMemberService;

    public RoomMemberController(RoomMemberService roomMemberService) {
        this.roomMemberService = roomMemberService;
    }

    @PostMapping("/{roomId}/join")
    public ResponseEntity<JoinRoomResponse> joinPublicRoom(
            @PathVariable Long roomId,
            Principal principal) {

        JoinRoomResponse response =
                roomMemberService.joinPublicRoom(
                        roomId,
                        principal.getName());

        return ResponseEntity.ok(response);
    }
    @PostMapping("/{roomId}/leave")
    public ResponseEntity<LeaveRoomResponse> leaveRoom(
            @PathVariable Long roomId,
            Principal principal) {

        LeaveRoomResponse response =
                roomMemberService.leavePublicRoom(
                        roomId,
                        principal.getName()
                );

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{roomId}/members")
    public ResponseEntity<List<JoinRoomResponse>> getRoomMembers(@PathVariable Long roomId){
    	List<JoinRoomResponse> members=roomMemberService.getRoomMembers(roomId);
    	return ResponseEntity.ok(members);
    }
}