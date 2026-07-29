package com.studyroom.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studyroom.backend.dto.CreateRoomRequest;
import com.studyroom.backend.dto.RoomResponse;
import com.studyroom.backend.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }


    // ------------------------------------------------
    // 1. CREATE PUBLIC ROOM
    // POST /api/rooms/create-public-room
    // ------------------------------------------------

    @PostMapping("/create-public-room")
    public ResponseEntity<RoomResponse> createPublicRoom(
            @RequestBody CreateRoomRequest request) {

        RoomResponse response = roomService.createPublicRoom(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // ------------------------------------------------
    // 2. GET ALL ACTIVE PUBLIC ROOMS
    // GET /api/rooms/public-rooms
    // ------------------------------------------------

    @GetMapping("/public-rooms")
    public ResponseEntity<List<RoomResponse>> getAllPublicRooms() {

        List<RoomResponse> rooms =
                roomService.getAllPublicRooms();

        return ResponseEntity.ok(rooms);
    }


    // ------------------------------------------------
    // 3. GET PUBLIC ROOM BY ID
    // GET /api/rooms/public-room/{roomId}
    // ------------------------------------------------

    @GetMapping("/public-room/{roomId}")
    public ResponseEntity<RoomResponse> getRoomById(
            @PathVariable Long roomId) {

        RoomResponse room =
                roomService.getRoomById(roomId);

        return ResponseEntity.ok(room);
    }
}