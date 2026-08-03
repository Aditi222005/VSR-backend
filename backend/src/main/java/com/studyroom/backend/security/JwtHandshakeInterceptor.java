package com.studyroom.backend.security;

import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;
@Component
public class JwtHandshakeInterceptor
        implements HandshakeInterceptor {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    public JwtHandshakeInterceptor(
            JwtUtil jwtUtil,
            CustomUserDetailsService userDetailsService) {

        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @Override
    public boolean beforeHandshake(
            ServerHttpRequest request,
            ServerHttpResponse response,
            WebSocketHandler wsHandler,
            Map<String, Object> attributes) throws Exception {

        System.out.println("========== HANDSHAKE ==========");

        String authHeader =
                request.getHeaders().getFirst("Authorization");

        System.out.println("Authorization Header = " + authHeader);

        if (authHeader == null) {
            System.out.println("Header Missing");
            return false;
        }

        String token = authHeader.substring(7);

        System.out.println("Token = " + token);

        boolean valid = jwtUtil.isTokenValid(token);

        System.out.println("Valid = " + valid);

        if (!valid) {
            return false;
        }

        String email = jwtUtil.extractEmail(token);

        System.out.println("Email = " + email);

        UserDetails user =
                userDetailsService.loadUserByUsername(email);

        attributes.put("user", user);

        return true;
    }
    @Override
    public void afterHandshake(
            ServerHttpRequest request,
            ServerHttpResponse response,
            WebSocketHandler wsHandler,
            Exception exception) {

    }

}