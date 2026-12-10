package com.dcl.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.dto.OrderDto;
import com.dcl.dto.ProductDto;
import com.dcl.entity.Orders;
import com.dcl.repo.OrdersRepo;
import com.dcl.request.CreateOrder;
import com.dcl.response.ApiResponse;

@Service
public class OrderService {

	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private FeignService fservice;
	
	@Autowired
	private OrdersRepo orepo;
	
	public List<ProductDto> getAllProducts(){
		ApiResponse response=fservice.getAllProduct();
		List<ProductDto> dtoList=(List<ProductDto>)response.getData();
		return dtoList;
	}
	
	public OrderDto orderProduct(CreateOrder order) {
		
		return null;
	}
	
}
