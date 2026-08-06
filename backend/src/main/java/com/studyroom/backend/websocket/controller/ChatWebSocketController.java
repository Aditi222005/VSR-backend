package com.studyroom.backend.websocket.controller;

import java.security.Principal;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import com.studyroom.backend.service.ChatService;
import com.studyroom.backend.websocket.dto.ChatMessageRequest;

@Controller
public class ChatWebSocketController {

    private final ChatService chatService;

    public ChatWebSocketController(ChatService chatService) {
        this.chatService = chatService;
    }
    @MessageMapping("/chat.send")
    public void sendMessage(
            ChatMessageRequest request,
            Principal principal) {

        System.out.println("========== CHAT CONTROLLER ==========");
        System.out.println("Request : " + request);
        System.out.println("Principal : " + principal);

        chatService.sendMessage(
                request,
                principal.getName()
        );
    }
}