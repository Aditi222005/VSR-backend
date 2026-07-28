package com.studyroom.backend.security;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.studyroom.backend.entity.Role;
import com.studyroom.backend.entity.User;
import com.studyroom.backend.repository.UserRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		// TODO Auto-generated method stub
		OAuth2User oauthUser=(OAuth2User) authentication.getPrincipal();
		String email=oauthUser.getAttribute("email");
		String name=oauthUser.getAttribute("name");
		
		User user=userRepository.findByEmail(email).orElseGet(()->createGoogleUser(email,name));
		String token=jwtUtil.generateToken(user.getEmail());
		response.sendRedirect("http://localhost:4200/oauth-success?token="+token);
	}

	private User createGoogleUser(String email, String name) {
		// TODO Auto-generated method stub
		User user=new User();
		user.setName(name);
		user.setEmail(email);
		
		String baseUsername=email.substring(0,email.indexOf("@"));
		
		String username=baseUsername;
		
		if(userRepository.existsByUsername(username)) {
			username=baseUsername+"_"+UUID.randomUUID().toString().substring(0,6);
			
		}
		user.setUsername(username);
		user.setProvider("GOOGLE");	
		user.setRole(Role.USER);
		user.setCreatedAt(LocalDateTime.now());
		
		user.setPassword(null);
		return userRepository.save(user);
		
	}
	
	
}
