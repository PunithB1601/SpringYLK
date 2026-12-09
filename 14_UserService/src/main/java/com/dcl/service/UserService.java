package com.dcl.service;

import java.util.List;

import com.dcl.dto.UserDto;
import com.dcl.request.UserLoginRequest;
import com.dcl.request.UserRegisterRequest;
import com.dcl.request.UserUpdateRequest;

public interface UserService {

	public UserDto signup(UserRegisterRequest request);
	
	public UserDto login(UserLoginRequest request);
	
	public UserDto getById(Integer userId);
	
	public List<UserDto> getAll();
	
	public void deleteUserById(Integer userId);
	
	public UserDto updateUser(Integer userId, UserUpdateRequest request);
}
