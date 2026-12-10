package com.dcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.dto.ProductDto;
import com.dcl.request.CreateProductRequest;
import com.dcl.response.ApiResponse;
import com.dcl.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService pservice;
	
	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody CreateProductRequest request){
		ProductDto dto=pservice.create(request);
		return ResponseEntity.ok().body(new ApiResponse<>("Product Created!",dto,HttpStatus.OK));
	}
	
	@GetMapping("/get/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable Integer productId){
		ProductDto dto=pservice.getProductById(productId);
		return ResponseEntity.ok().body(new ApiResponse<>("Product Info!",dto,HttpStatus.OK));
	}
	
	@GetMapping("/get")
	public ResponseEntity<?> getAllProducts(){
		List<ProductDto> dtoList=pservice.getAllProducts();
		return ResponseEntity.ok().body(new ApiResponse<>("Products List!",dtoList,HttpStatus.OK));
	}
}
