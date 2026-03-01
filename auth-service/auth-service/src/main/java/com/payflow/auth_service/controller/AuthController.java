package com.payflow.auth_service.controller;

import java.net.http.HttpRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payflow.auth_service.common.ApiResponse;
import com.payflow.auth_service.dto.LoginRequest;
import com.payflow.auth_service.dto.RegisterRequest;
import com.payflow.auth_service.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
	
private final AuthService authService;
	
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest request, HttpServletRequest httpRequest){
    	String ip = httpRequest.getRemoteAddr();
    	ApiResponse<String> response = authService.login(request,ip);
    	return ResponseEntity.ok(response);
    }
    
    
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(@RequestBody LoginRequest request, HttpServletRequest httpRequest){
    	String ip = httpRequest.getRemoteAddr();
    	ApiResponse<String> response = authService.logout(request,ip);
    	return ResponseEntity.ok(response);
    }
    
    public String getClientIp(HttpServletRequest request) {
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader == null || xfHeader.isEmpty()) {
            return request.getRemoteAddr();
        }
        return xfHeader.split(",")[0]; 
    }
}
