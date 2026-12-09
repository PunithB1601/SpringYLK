package com.dcl.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.dto.UserDto;
import com.dcl.entity.User;
import com.dcl.repository.UserRepository;
import com.dcl.request.UserLoginRequest;
import com.dcl.request.UserRegisterRequest;
import com.dcl.request.UserUpdateRequest;
import com.dcl.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private UserRepository urepo;
	
	@Override
	public UserDto signup(UserRegisterRequest request) {
		User user=mapper.map(request, User.class);
		user=urepo.save(user);
		UserDto dto=mapper.map(user, UserDto.class);
		return dto;
	//	return mapper.map(urepo.save(mapper.map(request, User.class)),UserDto.class);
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

	@Override
	public UserDto getById(Integer userId) {

		User user=urepo.findById(userId).orElse(null);
		
		if(user==null) {
			throw new RuntimeException("User not found!");
		}
		
		UserDto dto=new UserDto();
		dto.setEmail(user.getEmail());
		dto.setUserId(user.getUserId());
		
		return dto;
	}

	@Override
	public List<UserDto> getAll() {
		List<User> users=urepo.findAll();
		List<UserDto> dtos=
		users.stream()
			 .map(user->mapper.map(user, UserDto.class))
			 .toList();
		
		return dtos;
	}

	@Override
	public void deleteUserById(Integer userId) {
		urepo.deleteById(userId);
	}

	@Override
	public UserDto updateUser(Integer userId, UserUpdateRequest request) {
		
		User user=urepo.findById(userId).orElse(null);
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		user=urepo.save(user);
		
		UserDto dto=new UserDto();
		dto.setEmail(user.getEmail());
		dto.setUserId(user.getUserId());
		return dto;
	}

}
