package com.studyroom.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.studyroom.backend.service.ChatService;
import com.studyroom.backend.websocket.dto.ChatMessageResponse;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/room/{roomId}")
    public ResponseEntity<List<ChatMessageResponse>> getChatHistory(
            @PathVariable Long roomId) {

        return ResponseEntity.ok(
                chatService.getChatHistory(roomId)
        );
    }
}