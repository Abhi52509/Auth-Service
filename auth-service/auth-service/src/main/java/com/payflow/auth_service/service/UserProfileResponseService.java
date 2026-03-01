package com.payflow.auth_service.service;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.payflow.auth_service.common.ApiMessage;
import com.payflow.auth_service.common.ApiResponse;
import com.payflow.auth_service.dto.ChangePasswordRequest;
import com.payflow.auth_service.dto.RegisterRequest;
import com.payflow.auth_service.dto.UpdateProfileRequest;
import com.payflow.auth_service.dto.UserProfileResponse;
import com.payflow.auth_service.entity.User;
import com.payflow.auth_service.repository.UserRepository;
import com.payflow.auth_service.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserProfileResponseService {
	
	private final UserRepository userRepository;
	private final JwtUtil jwtUtil;
	private final BCryptPasswordEncoder passwordEncoder;
	
	public ApiResponse<String> register(RegisterRequest request){
		if(userRepository.findByEmail(request.getEmail()).isPresent()) {
		return new ApiResponse<>(false, ApiMessage.USER_ALREADY_EXISTS.getMessage(), null);	
		}
		  User user = User.builder()
		            .name(request.getName())
		            .email(request.getEmail())
		            .password(passwordEncoder.encode(request.getPassword()))
		            .role("USER")
		            .build();
		  userRepository.save(user);
		return new ApiResponse<>(true, ApiMessage.USER_REGISTERED.getMessage(), null);
		
	}
	
	public UserProfileResponse getProfile(String header) {
	    String token = header.substring(7);
	    String email = jwtUtil.extractEmail(token);
		User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException(ApiMessage.USER_NOT_FOUND.getMessage()));
		UserProfileResponse userProfileResponse = UserProfileResponse.builder().id(user.getId()).name(user.getName()).email(user.getEmail()).build();
		return userProfileResponse;
	}
	
	public ApiResponse<UserProfileResponse> updateProfile( String header, UpdateProfileRequest request) {
		 String token = header.substring(7);
		 String email = jwtUtil.extractEmail(token);
		 User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException(ApiMessage.USER_NOT_FOUND.getMessage()));
		// Update allowed fields only
		  user.setName(request.getName());
		  user.setPhone(request.getPhone());
		  userRepository.save(user);
		  UserProfileResponse profileResponse = mapToProfile(user);
		return new ApiResponse<UserProfileResponse>(true,  ApiMessage.PROFILE_UPDATED.getMessage(), profileResponse);
	}
	
	private UserProfileResponse mapToProfile(User user) {
		UserProfileResponse res = new UserProfileResponse();
		 res.setId(user.getId());
		 res.setName(user.getName());
		 res.setEmail(user.getEmail());
		 return res;
	}

	public ApiResponse<String> changePassword(String header,ChangePasswordRequest changePasswordRequest){
		String token = header.substring(7);
        String email = jwtUtil.extractEmail(token);
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException(ApiMessage.USER_NOT_FOUND.getMessage()));
        if(!passwordEncoder.matches(changePasswordRequest.getOldPassword(), user.getPassword())) {
        	throw new RuntimeException(ApiMessage.INVALID_OLD_PASSWORD.getMessage());
        }
        if(!changePasswordRequest.getNewPassword().equals(changePasswordRequest.getConfirmPassword())) {
        	throw new RuntimeException(ApiMessage.PASSWORD_MISMATCH.getMessage());
        }
        user.setPassword(passwordEncoder.encode(changePasswordRequest.getNewPassword()));
        userRepository.save(user);
        return new ApiResponse<String>(true, ApiMessage.PASSWORD_CHANGE.getMessage(),null);
	}
	
	
	
}
