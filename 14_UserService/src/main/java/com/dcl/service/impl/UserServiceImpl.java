package com.dcl.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.dto.UserDto;
import com.dcl.entity.User;
import com.dcl.repository.UserRepository;
import com.dcl.request.UserLoginRequest;
import com.dcl.request.UserRegisterRequest;
import com.dcl.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository urepo;
	
	@Override
	public UserDto signup(UserRegisterRequest request) {
		
		User user=new User();
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		user=urepo.save(user);
		
		UserDto dto=new UserDto();
		dto.setEmail(user.getEmail());
		dto.setUserId(user.getUserId());
		
		return dto;
	}

	@Override
	public UserDto login(UserLoginRequest request) {
		
		//Email Validation
		User existing=urepo.findByEmail(request.getEmail()).orElse(null);
		
		if(existing==null) {
			throw new RuntimeException("Invalid Email Id!");
		}
		
		//Password Validation
		if(!existing.getPassword().equals(request.getPassword())) {
			throw new RuntimeException("Invalid Password");
		}
		
		UserDto dto=new UserDto();
		dto.setEmail(existing.getEmail());
		dto.setUserId(existing.getUserId());
		
		return dto;
	}

}
