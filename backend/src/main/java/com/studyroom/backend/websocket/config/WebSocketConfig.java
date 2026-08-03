package com.studyroom.backend.websocket.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
import org.springframework.web.socket.server.support.DefaultHandshakeHandler;

import com.studyroom.backend.security.CustomHandshakeHandler;
import com.studyroom.backend.security.JwtHandshakeInterceptor;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{
	private final JwtHandshakeInterceptor jwtHandshakeInterceptor;

	public WebSocketConfig(
	        JwtHandshakeInterceptor jwtHandshakeInterceptor) {

	    this.jwtHandshakeInterceptor = jwtHandshakeInterceptor;
	}

	
	public void registerStompEndpoints(StompEndpointRegistry registry) {
		registry.addEndpoint("/ws")
       
        .setAllowedOriginPatterns("*")
         .setAllowedOrigins(
                "http://localhost:4200",
                "chrome-extension://lhbjghocjpcoecemiikamjijoonopgll"
        );;
	}
	public void configureMessageBroker(MessageBrokerRegistry registry) {
		registry.enableSimpleBroker("/topic"); //Server → Client broadcasts
		registry.setApplicationDestinationPrefixes("/app");    //Client → Server messages
	} 
	@Bean
	public DefaultHandshakeHandler handshakeHandler() {
	    return new CustomHandshakeHandler();
	}
}
