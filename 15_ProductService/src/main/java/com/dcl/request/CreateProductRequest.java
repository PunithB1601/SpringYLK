package com.dcl.request;

import lombok.Data;

@Data
public class CreateProductRequest {

	private String productName;
	
	private Double price;
}
