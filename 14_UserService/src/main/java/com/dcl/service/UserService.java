package com.dcl.service;

import com.dcl.dto.UserDto;
import com.dcl.request.UserLoginRequest;
import com.dcl.request.UserRegisterRequest;

public interface UserService {

	public UserDto signup(UserRegisterRequest request);
	
	public UserDto login(UserLoginRequest request);
}
