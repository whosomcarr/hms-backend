package com.data.dto.user;

import jakarta.validation.constraints.NotBlank;

public class UserRequestDto {
	
	
    @NotBlank(message = "Name cannoyt be empty")
	private String name ;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
