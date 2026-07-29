package com.studyroom.backend.service;

import org.springframework.stereotype.Service;

import com.studyroom.backend.dto.JoinRoomResponse;
import com.studyroom.backend.entity.Room;
import com.studyroom.backend.entity.RoomMember;
import com.studyroom.backend.entity.User;
import com.studyroom.backend.repository.RoomMemberRepository;
import com.studyroom.backend.repository.RoomRepository;
import com.studyroom.backend.repository.UserRepository;
import com.studyroom.backend.util.RoomType;

@Service
public class RoomMemberService {

    private final RoomMemberRepository roomMemberRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public RoomMemberService(
            RoomMemberRepository roomMemberRepository,
            RoomRepository roomRepository,
            UserRepository userRepository) {

        this.roomMemberRepository = roomMemberRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    public JoinRoomResponse joinPublicRoom(
            Long roomId,
            String principalName) {

        // 1. Find room
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Room not found with id: " + roomId
                        )
                );

        // 2. Room must be public
        if (room.getRoomType() != RoomType.PUBLIC) {
            throw new RuntimeException(
                    "This room is not a public room"
            );
        }

        // 3. Room must be active
        if (!room.isActive()) {
            throw new RuntimeException(
                    "This room is currently inactive"
            );
        }

        // 4. Find authenticated user
        User user = userRepository
                .findByUsernameOrEmail(
                        principalName,
                        principalName
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Authenticated user not found: "
                                        + principalName
                        )
                );

        // 5. Check existing membership
        RoomMember existingMember =
                roomMemberRepository
                        .findByRoomIdAndUserId(
                                roomId,
                                user.getId()
                        )
                        .orElse(null);

        if (existingMember != null) {

            // Already joined
            if (existingMember.isActive()) {
                throw new RuntimeException(
                        "User has already joined this room"
                );
            }

            // Previously left -> join again
            existingMember.setActive(true);

            RoomMember savedMember =
                    roomMemberRepository.save(existingMember);

            return convertToResponse(savedMember);
        }

        // 6. Count active users
        long currentMembers =
                roomMemberRepository
                        .countByRoomIdAndActiveTrue(roomId);

        // 7. Check room capacity
        if (currentMembers >= room.getCapacity()) {
            throw new RuntimeException(
                    "Room capacity reached"
            );
        }

        // 8. Create membership
        RoomMember member = new RoomMember();

        member.setRoom(room);
        member.setUser(user);
        member.setActive(true);

        RoomMember savedMember =
                roomMemberRepository.save(member);

        return convertToResponse(savedMember);
    }

    private JoinRoomResponse convertToResponse(
            RoomMember member) {

        return new JoinRoomResponse(
                member.getRoom().getId(),
                member.getRoom().getName(),
                member.getUser().getId(),
                member.getUser().getUsername(),
                member.getJoinedAt(),
                member.isActive()
        );
    }
}