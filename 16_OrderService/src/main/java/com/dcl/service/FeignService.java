package com.dcl.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.dcl.response.ApiResponse;

@FeignClient(name = "PRODUCT-SERVICE",url="http://localhost:8087/product")
public interface FeignService {

	@GetMapping("/get")
	public ApiResponse getAllProduct();
	
}
