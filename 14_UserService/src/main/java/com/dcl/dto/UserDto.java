package com.dcl.dto;

import lombok.Data;

@Data  //UserRegisterResponse
public class UserDto {

	private Integer userId;
	
	private String email;
	
	private ProfileDto pdto;
}
