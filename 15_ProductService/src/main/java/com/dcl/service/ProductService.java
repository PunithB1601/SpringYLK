package com.dcl.service;

import java.util.List;

import com.dcl.dto.ProductDto;
import com.dcl.request.CreateProductRequest;

public interface ProductService {

	public ProductDto create(CreateProductRequest request);
	
	public ProductDto getProductById(Integer productId);
	
	public List<ProductDto> getAllProducts();
	
}
