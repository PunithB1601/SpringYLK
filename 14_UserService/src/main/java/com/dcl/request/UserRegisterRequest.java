package com.dcl.request;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UserRegisterRequest {

	private String firstName;
	
	private String lastName;
	
	private String phone;
	
	private LocalDate dob;
	
	private String email;
	
	private String password;
	
}
