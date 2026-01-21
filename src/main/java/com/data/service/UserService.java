package com.data.service;

import com.data.dto.auth.RegisterRequestDto;
import com.data.dto.user.UserRequestDto;
import com.data.dto.user.UserResponseDto;

public interface UserService {
	
	String registerUser(RegisterRequestDto request);
	
	UserResponseDto getUserProfile(String email);

	void updateUserProfile(String email, UserRequestDto requestDto);
	
	

}
