package com.studyroom.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.studyroom.backend.dto.CreateRoomRequest;
import com.studyroom.backend.dto.RoomResponse;
import com.studyroom.backend.entity.Room;
import com.studyroom.backend.repository.RoomRepository;
import com.studyroom.backend.util.RoomType;

@Service
public class RoomService {

    private final RoomRepository roomRepository;


    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }


    // ------------------------------------------------
    // 1. CREATE PUBLIC ROOM
    // ------------------------------------------------

    public RoomResponse createPublicRoom(
            CreateRoomRequest request) {

        Room room = new Room();

        room.setName(request.name());
        room.setDescription(request.description());
        room.setMusicEnabled(request.musicEnabled());
        room.setCapacity(request.capacity());

        // Backend decides these values
        room.setRoomType(RoomType.PUBLIC);
        room.setActive(true);

        Room savedRoom = roomRepository.save(room);

        return convertToRoomResponse(savedRoom);
    }


    // ------------------------------------------------
    // 2. GET ALL ACTIVE PUBLIC ROOMS
    // ------------------------------------------------

    public List<RoomResponse> getAllPublicRooms() {

        List<Room> rooms =
                roomRepository
                    .findByRoomTypeAndActiveTrue(RoomType.PUBLIC);

        return rooms.stream()
                .map(this::convertToRoomResponse)
                .toList();
    }


    // ------------------------------------------------
    // 3. GET PUBLIC ROOM BY ID
    // ------------------------------------------------

    public RoomResponse getRoomById(Long roomId) {

        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Room not found with id: " + roomId
                        )
                );

        return convertToRoomResponse(room);
    }


    // ------------------------------------------------
    // ENTITY -> DTO CONVERSION
    // ------------------------------------------------

    private RoomResponse convertToRoomResponse(Room room) {

        return new RoomResponse(
                room.getId(),
                room.getName(),
                room.getDescription(),
                room.getRoomType(),
                room.isMusicEnabled(),
                room.getCapacity(),
                room.isActive()
        );
    }
    public Room getRoomEntity(Long roomId) {

        return roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Room not found with id: " + roomId));
    }
}