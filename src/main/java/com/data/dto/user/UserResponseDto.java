package com.data.dto.user;

public class UserResponseDto {
	
	private String name;
    private String email;

    public UserResponseDto() {
    }

    public UserResponseDto(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}


