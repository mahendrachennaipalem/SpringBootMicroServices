package com.mukudhgroup.product.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
  
	@GetMapping("/test")
	public String Test()
	{
		return "Product Service is rnning";
	}
	
}
