package com.studyroom.backend.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.studyroom.backend.entity.Room;
import com.studyroom.backend.entity.RoomMember;
import com.studyroom.backend.entity.User;
import com.studyroom.backend.repository.RoomMemberRepository;
import com.studyroom.backend.repository.RoomRepository;
import com.studyroom.backend.repository.UserRepository;
import com.studyroom.backend.websocket.dto.ChatMessageRequest;
import com.studyroom.backend.websocket.dto.ChatMessageResponse;
import com.studyroom.backend.websocket.service.WebSocketEventPublisher;

@Service
public class ChatService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final RoomMemberRepository roomMemberRepository;
    private final WebSocketEventPublisher eventPublisher;

    public ChatService(
            RoomRepository roomRepository,
            UserRepository userRepository,
            RoomMemberRepository roomMemberRepository,
            WebSocketEventPublisher eventPublisher) {

        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.roomMemberRepository = roomMemberRepository;
        this.eventPublisher = eventPublisher;
    }

    public void sendMessage(
            ChatMessageRequest request,
            String principalName) {

        System.out.println("========== CHAT SERVICE ==========");
        System.out.println("Principal = " + principalName);
        System.out.println("RoomId = " + request.roomId());
        System.out.println("Message = " + request.message());

        // 1. Find room
        Room room = roomRepository.findById(request.roomId())
                .orElseThrow(() -> {
                    System.out.println("ROOM NOT FOUND");
                    return new RuntimeException("Room not found");
                });

        System.out.println("Room found");

        // 2. Find authenticated user
        User user = userRepository
                .findByUsernameOrEmail(
                        principalName,
                        principalName
                )
                .orElseThrow(() -> {
                    System.out.println("USER NOT FOUND");
                    return new RuntimeException("User not found");
                });

        System.out.println("User found: " + user.getUsername());

        // 3. Verify user is an active member
        RoomMember member =
                roomMemberRepository
                        .findByRoomIdAndUserId(
                                room.getId(),
                                user.getId()
                        )
                        .orElseThrow(() -> {
                            System.out.println("MEMBER NOT FOUND");
                            return new RuntimeException(
                                    "User is not a room member"
                            );
                        });

        System.out.println("Member found");

        if (!member.isActive()) {
            System.out.println("Member inactive");
            throw new RuntimeException(
                    "User has left the room"
            );
        }

        // 4. Create response
        ChatMessageResponse response =
                new ChatMessageResponse(
                        room.getId(),
                        user.getId(),
                        user.getUsername(),
                        request.message(),
                        LocalDateTime.now()
                );

        System.out.println("Publishing chat message...");

        // 5. Broadcast message
        eventPublisher.publishChatMessage(response);

        System.out.println("Chat published successfully");
    }

}