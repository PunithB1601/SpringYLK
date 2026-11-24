package com.ecomm.app.request;

import com.ecomm.app.enums.RoleName;

import lombok.Data;

@Data
public class UserRegisterRequest {

	private String email;
	
	private String password;
	
	private String firstName;
	
	private String lastName;
	
	private String phone;
	
	private RoleName roleName;
	
}
