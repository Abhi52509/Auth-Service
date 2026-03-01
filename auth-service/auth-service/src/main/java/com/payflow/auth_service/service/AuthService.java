package com.payflow.auth_service.service;

import java.time.LocalDateTime;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.payflow.auth_service.common.ApiMessage;
import com.payflow.auth_service.common.ApiResponse;
import com.payflow.auth_service.dto.LoginRequest;
import com.payflow.auth_service.entity.User;
import com.payflow.auth_service.entity.UserSession;
import com.payflow.auth_service.repository.UserRepository;
import com.payflow.auth_service.repository.UserSessionRepository;
import com.payflow.auth_service.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final UserRepository userRepository;
	private final UserSessionRepository userSessionRepository;
	private final BCryptPasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	
	public ApiResponse<String> login(LoginRequest request, String ip){
		User user = userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new RuntimeException(ApiMessage.INVALID_CREDENTIALS.getMessage()));
	    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	    	return new ApiResponse<>(true, ApiMessage.INVALID_CREDENTIALS.getMessage(),null);
	    }
	    String token = jwtUtil.generateToken(user.getEmail());
	    UserSession session = new UserSession();
	    session.setUserId(user.getUserId());
	    session.setToken(token);
	    session.setLoginTime(LocalDateTime.now());
	    session.setActive(true);
	    session.setIpAddress(ip);
	    userSessionRepository.save(session);
		return new ApiResponse<>(true, ApiMessage.LOGIN_SUCCESS.getMessage(),token);
	}
	
	public ApiResponse<String> logout(LoginRequest loginRequest, String ip){
		User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(() -> new RuntimeException(ApiMessage.INVALID_CREDENTIALS.getMessage()));
		String token = jwtUtil.generateToken(user.getEmail());
		//  Find active session
		UserSession session = userSessionRepository.findByTokenAndActiveTrue(token).orElseThrow(() -> new RuntimeException(ApiMessage.SESSSION_LOGGED.getMessage()));
		    session.setLoginTime(LocalDateTime.now());
		    session.setActive(false);
		    session.setIpAddress(ip);
		    userSessionRepository.saveAndFlush(session);
		    return new ApiResponse<>(true, ApiMessage.LOGOUT_SUCCESS.getMessage(),token);
	}
	
}
