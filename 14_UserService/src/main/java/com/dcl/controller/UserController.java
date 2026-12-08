package com.dcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.dto.UserDto;
import com.dcl.request.UserLoginRequest;
import com.dcl.request.UserRegisterRequest;
import com.dcl.response.ApiResponse;
import com.dcl.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	
	@Autowired
	private UserService uservice;
	
	@PostMapping("/create")
	public ResponseEntity<?> signup(@RequestBody UserRegisterRequest request){
		UserDto dto=uservice.signup(request);
		return ResponseEntity.ok().body(dto);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserLoginRequest request){
		UserDto dto=uservice.login(request);
		ApiResponse response=new ApiResponse<>("Login Success", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
}
