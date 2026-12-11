package com.dcl.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.dcl.dto.ProfileDto;
import com.dcl.dto.UserDto;
import com.dcl.entity.Profile;
import com.dcl.entity.User;
import com.dcl.exception.AppException;
import com.dcl.repository.ProfileRepository;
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
	
	@Autowired
	private ProfileRepository prepo;
	
	@Override
	public UserDto signup(UserRegisterRequest request) {
		
		//whether already email is present or not
		User existing=urepo.findByEmail(request.getEmail()).orElse(null);
		if(existing!=null) {
			throw new AppException("Email Id already exists!", HttpStatus.CONFLICT);
		}
		
		User user=mapper.map(request, User.class);
		user=urepo.save(user);
		
		Profile p=mapper.map(request, Profile.class);
		p.setUser(user);
		p=prepo.save(p);
		
		ProfileDto pdto=mapper.map(p, ProfileDto.class);
		
		UserDto dto=mapper.map(user, UserDto.class);
		dto.setPdto(pdto);
		return dto;
	//	return mapper.map(urepo.save(mapper.map(request, User.class)),UserDto.class);
	}

	@Override
	public UserDto login(UserLoginRequest request) {
		
		//Email Validation
		User existing=urepo.findByEmail(request.getEmail()).orElse(null);
		if(existing==null) {
			throw new AppException("Invalid Email Id!",HttpStatus.BAD_REQUEST);
		}
		
		//Password Validation
		if(!existing.getPassword().equals(request.getPassword())) {
			throw new AppException("Invalid Password",HttpStatus.BAD_REQUEST);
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
			throw new AppException("User not found!",HttpStatus.NOT_FOUND);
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
