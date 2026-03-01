package com.payflow.auth_service.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApiMessage {

	USER_REGISTERED("User registered successfully"),
    USER_ALREADY_EXISTS("User already exists"),
    LOGIN_SUCCESS("Login successful"),
    INVALID_CREDENTIALS("Invalid email or password"),
    USER_NOT_FOUND("User not found"),
	PROFILE_UPDATED("Profile updated successfully"),
	PASSWORD_MISMATCH("New password and confirm password do not match"),
	PASSWORD_CHANGE("Password change successfully"),
	INVALID_OLD_PASSWORD("Invalid old password"),
	SESSSION_LOGGED("Session not found or already logged out"),
	LOGOUT_SUCCESS("Logout successful");
	private final String message;
}
