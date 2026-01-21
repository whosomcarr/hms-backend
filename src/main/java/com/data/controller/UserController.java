package com.data.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.dto.user.UserRequestDto;
import com.data.dto.user.UserResponseDto;
import com.data.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {
	
	@Autowired
	private UserService userService ;
	
//	@PreAuthorize("hasRole('USER','ADMIN')")
	@GetMapping("/profile")
	public ResponseEntity<String>getUserProfile(Authentication authentication){
		String email = authentication.getName();
		UserResponseDto response = userService.getUserProfile(email);
		return ResponseEntity.ok("Welcome "+authentication.getName());
	}
	
	
	
	@PutMapping("/profile")
	public ResponseEntity<String> updateUserProfile(
			Authentication authentication,
			@Valid@RequestBody
			UserRequestDto requestDto
			){
		String email =authentication.getName();
		userService.updateUserProfile(email,requestDto);
		return ResponseEntity.ok("Profile updated Successfully");
		}

}
