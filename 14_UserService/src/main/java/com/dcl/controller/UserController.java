package com.dcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.dto.UserDto;
import com.dcl.request.UserLoginRequest;
import com.dcl.request.UserRegisterRequest;
import com.dcl.request.UserUpdateRequest;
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
		ApiResponse response=new ApiResponse<>("Registration Success", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserLoginRequest request){
		UserDto dto=uservice.login(request);
		ApiResponse response=new ApiResponse<>("Login Success", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@GetMapping("/get/{userId}")
	public ResponseEntity<?> getById(@PathVariable Integer userId){
		UserDto dto=uservice.getById(userId);
		ApiResponse response=new ApiResponse<>("User Info", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@GetMapping("/get")
	public ResponseEntity<?> getAll(){
		List<UserDto> dtos=uservice.getAll();
		ApiResponse response=new ApiResponse<>("List of Users", dtos, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<?> deleteById(@PathVariable Integer userId){
		uservice.deleteUserById(userId);
		ApiResponse response=new ApiResponse<>("User account deleted", null, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
	@PutMapping("/update/{userId}")
	public ResponseEntity<?> updateUser(@PathVariable Integer userId, @RequestBody UserUpdateRequest request){
		UserDto dto=uservice.updateUser(userId, request);
		ApiResponse response=new ApiResponse<>("User updated successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
	}
	
}
