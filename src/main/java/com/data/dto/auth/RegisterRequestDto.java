package com.data.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDto {
	
	@NotBlank(message = "Name is required")
	private String name ;
	
	@Email(message = "Invalid Format")
	@NotBlank(message = "Email is required")
	private String email ;
	
	@NotBlank(message = "Password is required")
	@Size(min = 6,message = ("Password Must be at least 6 charecters"))
	private String password ;
	
	@NotBlank
	@Size(min=8)
	private String contact ;
	
	
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
