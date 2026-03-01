package com.payflow.auth_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payflow.auth_service.common.ApiResponse;
import com.payflow.auth_service.dto.ChangePasswordRequest;
import com.payflow.auth_service.dto.RegisterRequest;
import com.payflow.auth_service.dto.UpdateProfileRequest;
import com.payflow.auth_service.dto.UserProfileResponse;
import com.payflow.auth_service.service.UserProfileResponseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

	private final UserProfileResponseService  profileResponseService;
	
    @PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register(@RequestBody RegisterRequest request){
		ApiResponse<String> response = profileResponseService.register(request);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<UserProfileResponse> profile(@RequestHeader("Authorization") String header){
		UserProfileResponse response = profileResponseService.getProfile(header);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ApiResponse<UserProfileResponse>> updateProfile(@RequestHeader("Authorization") String header, @RequestBody UpdateProfileRequest request) {
	    ApiResponse<UserProfileResponse> response = profileResponseService.updateProfile(header, request);
	    return ResponseEntity.ok(response);
	}
	
	@PutMapping("/change-password")
	public ResponseEntity<ApiResponse<String>> updatePassword(@RequestHeader("Authorization") String header, @RequestBody @Valid ChangePasswordRequest changePasswordRequest){
		ApiResponse<String> response = profileResponseService.changePassword(header, changePasswordRequest);
		return ResponseEntity.ok(response);
	}
	
	
	
}
