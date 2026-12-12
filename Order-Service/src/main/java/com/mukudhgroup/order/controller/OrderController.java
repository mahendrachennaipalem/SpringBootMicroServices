package com.mukudhgroup.order.controller;

@RestController
@RequestMapping("/orders")
public class OrderController {
	@GetMapping("/test")
	public String Test()
	{
		return "Product Service is running";
	}
}
