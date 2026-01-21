package com.data.service;

import com.data.dto.auth.AuthResponseDto;
import com.data.dto.auth.LoginRequestDto;

import jakarta.servlet.http.HttpServletResponse;

public interface AuthService {
     
	AuthResponseDto login(LoginRequestDto request);
}
