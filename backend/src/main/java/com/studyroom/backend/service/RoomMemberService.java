package com.studyroom.backend.service;

import java.time.LocalDateTime;
import com.studyroom.backend.entity.StudySession;
import java.util.List;

import org.springframework.stereotype.Service;


import com.studyroom.backend.dto.JoinRoomResponse;
import com.studyroom.backend.entity.Room;
import com.studyroom.backend.entity.RoomMember;
import com.studyroom.backend.entity.User;
import com.studyroom.backend.repository.RoomMemberRepository;
import com.studyroom.backend.repository.RoomRepository;
import com.studyroom.backend.repository.UserRepository;
import com.studyroom.backend.util.RoomEventType;
import com.studyroom.backend.util.RoomType;
import com.studyroom.backend.websocket.dto.LeaveRoomResponse;
import com.studyroom.backend.websocket.dto.ParticipantDto;
import com.studyroom.backend.websocket.dto.RoomEvent;
import com.studyroom.backend.websocket.dto.RoomParticipantsEvent;
import com.studyroom.backend.websocket.service.WebSocketEventPublisher;

@Service
public class RoomMemberService {

    private final RoomMemberRepository roomMemberRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final WebSocketEventPublisher eventPublisher;
    private final StudySessionService studySessionService;

    public RoomMemberService(
            RoomMemberRepository roomMemberRepository,
            RoomRepository roomRepository,
            UserRepository userRepository,
            WebSocketEventPublisher eventPublisher,
            StudySessionService studySessionService) {

        this.roomMemberRepository = roomMemberRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.eventPublisher=eventPublisher;
        this.studySessionService = studySessionService;
    }
    private void publishParticipantList(Long roomId) {

        List<RoomMember> activeMembers =
                roomMemberRepository.findByRoomIdAndActiveTrue(roomId);

        List<ParticipantDto> participants =
                activeMembers.stream()
                        .map(member -> new ParticipantDto(
                                member.getUser().getId(),
                                member.getUser().getUsername()
                        ))
                        .toList();

        RoomParticipantsEvent participantsEvent =
                new RoomParticipantsEvent(
                        roomId,
                        participants.size(),
                        participants
                );

        eventPublisher.publishParticipants(participantsEvent);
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
            long activeMembers =
                    roomMemberRepository.countByRoomIdAndActiveTrue(roomId);

            if (activeMembers == 1) {
                studySessionService.getOrCreateSession(room);
            }

            RoomMember savedMember =
                    roomMemberRepository.save(existingMember);
            RoomEvent event = new RoomEvent(
                    RoomEventType.USER_JOINED,
                    room.getId(),
                    user.getId(),
                    user.getUsername(),
                    user.getUsername() + " joined the room",
                    LocalDateTime.now()
            );
            eventPublisher.publishRoomEvent(event);

            publishParticipantList(room.getId());

            return convertToResponse(savedMember);
            
        }

        // 6. Count active users
        long currentMembers =
                roomMemberRepository
                        .countByRoomIdAndActiveTrue(roomId);
        boolean firstMember = (currentMembers == 0);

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
        if (firstMember) {
            studySessionService.getOrCreateSession(room);
        }
        RoomEvent event = new RoomEvent(
                RoomEventType.USER_JOINED,
                room.getId(),
                user.getId(),
                user.getUsername(),
                user.getUsername() + " joined the room",
                LocalDateTime.now()
        );

        eventPublisher.publishRoomEvent(event);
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
    public LeaveRoomResponse leavePublicRoom(
            Long roomId,
            String principalName) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException("Room not found"));

        User user = userRepository
                .findByUsernameOrEmail(
                        principalName,
                        principalName
                )
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        RoomMember member =
                roomMemberRepository
                        .findByRoomIdAndUserId(
                                roomId,
                                user.getId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Membership not found"
                                ));

        if (!member.isActive()) {

            throw new RuntimeException(
                    "User has already left this room"
            );

        }

        member.setActive(false);

        RoomMember savedMember =
                roomMemberRepository.save(member);
      
        long activeMembers =
                roomMemberRepository.countByRoomIdAndActiveTrue(roomId);

        System.out.println("===== LEAVE ROOM =====");
        System.out.println("Active members = " + activeMembers);

        if (activeMembers == 0) {
            System.out.println("Calling endSession()");
            studySessionService.endSession(room);
        }

        RoomEvent event = new RoomEvent(
                RoomEventType.USER_LEFT,
                room.getId(),
                user.getId(),
                user.getUsername(),
                user.getUsername() + " left the room",
                LocalDateTime.now()
        );

        eventPublisher.publishRoomEvent(event);
        publishParticipantList(room.getId());
        return new LeaveRoomResponse(
                room.getId(),
                room.getName(),
                user.getId(),
                user.getUsername(),
                savedMember.isActive()
        );
    }

	public List<JoinRoomResponse> getRoomMembers(Long roomId) {
		// TODO Auto-generated method stub
		Room room = roomRepository.findById(roomId).orElseThrow(()->new RuntimeException("Room not found with id: "+roomId));
		List<RoomMember>activeMembers=roomMemberRepository.findByRoomIdAndActiveTrue(roomId);
		return activeMembers.stream().map(this::convertToResponse).toList();
	}
	
    public boolean isUserActiveMember(Long roomId, String principalName) {

        User user = userRepository
                .findByUsernameOrEmail(principalName, principalName)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        RoomMember member = roomMemberRepository
                .findByRoomIdAndUserId(roomId, user.getId())
                .orElse(null);

        return member != null && member.isActive();
    }
	
}