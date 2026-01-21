package com.data.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.data.dto.auth.RegisterRequestDto;
import com.data.dto.user.UserRequestDto;
import com.data.dto.user.UserResponseDto;
import com.data.model.UserRole;
import com.data.repository.UserRepository;
import com.data.service.UserService;
//import com.data.model.*;
import com.data.model.User; 

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

    @Override
	public String registerUser(RegisterRequestDto request){
		
		if(userRepository.findByEmail(request.getEmail()).isPresent()) {
			return "Email already registerd";
		}
		
		
	    User user = new User();
	    
	    user.setName(request.getName());
	    user.setEmail(request.getEmail());
	    user.setContact(request.getContact());
	    

	    user.setPassword(passwordEncoder.encode(request.getPassword()));
	    

	    user.setRole(UserRole.ROLE_USER);


	    userRepository.save(user);
	    
	    return "User registered successfully";
	}

	@Override
	public UserResponseDto getUserProfile(String email) {
	     User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));
	     
	     return new UserResponseDto(
	    		 user.getName(),
	    		 user.getEmail());
	}

	@Override
	public void updateUserProfile(String email, UserRequestDto requestDto) {
		
		User user = userRepository.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    user.setName(requestDto.getName());
	    userRepository.save(user);
		  
		
	}

	
	
	
	
	

}
