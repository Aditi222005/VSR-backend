package com.studyroom.backend.websocket.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import com.studyroom.backend.websocket.dto.PomodoroState;
import com.studyroom.backend.websocket.dto.ChatMessageResponse;
import com.studyroom.backend.websocket.dto.RoomEvent;
import com.studyroom.backend.websocket.dto.RoomParticipantsEvent;

@Service
public class WebSocketEventPublisher {
	private final SimpMessagingTemplate messagingTemplate;
	public WebSocketEventPublisher(SimpMessagingTemplate messagingTemplate) {
		this.messagingTemplate=messagingTemplate;
	}
	public void publishRoomEvent(RoomEvent event) {
		messagingTemplate.convertAndSend("/topic/rooms/"+event.roomId(),event);
	}
	public void publishParticipants(
	        RoomParticipantsEvent event) {

	    messagingTemplate.convertAndSend(
	            "/topic/rooms/" + event.roomId() + "/participants",
	            event
	    );

	}
	public void publishChatMessage(
	        ChatMessageResponse message) {

	    System.out.println("========== PUBLISH CHAT ==========");
	    System.out.println("Destination : /topic/rooms/" + message.roomId() + "/chat");
	    System.out.println("Payload     : " + message);

	    messagingTemplate.convertAndSend(
	            "/topic/rooms/" + message.roomId() + "/chat",
	            message
	    );

	    System.out.println("convertAndSend completed");
	    System.out.println("=================================");
	}
	public void publishPomodoroState(
	        PomodoroState state) {

	    messagingTemplate.convertAndSend(
	            "/topic/rooms/" + state.roomId() + "/pomodoro",
	            state
	    );
	}}
