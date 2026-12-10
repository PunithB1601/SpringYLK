package com.dcl.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.dcl.dto.ProductDto;
import com.dcl.entity.Product;
import com.dcl.exception.AppException;
import com.dcl.repository.ProductRepository;
import com.dcl.request.CreateProductRequest;
import com.dcl.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private ProductRepository prepo;
	
	@Override
	public ProductDto create(CreateProductRequest request) {
		
		Product p=mapper.map(request, Product.class);
		p=prepo.save(p);
		return mapper.map(p, ProductDto.class);
	}

	@Override
	public ProductDto getProductById(Integer productId) {
		Product p=prepo.findById(productId).orElseThrow(()->new AppException("Product Not Found!", HttpStatus.NOT_FOUND));
		return mapper.map(p, ProductDto.class);
	}

	@Override
	public List<ProductDto> getAllProducts() {
		return prepo.findAll().stream()
					   		  .map(p->mapper.map(p, ProductDto.class))
					          .toList();
	}

}
