package com.prakash.Ecommerce_Multivendor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.response.ApiResponse;

@RestController
public class HomeController {

	@GetMapping("/demo")
	public ApiResponse message() {

		ApiResponse apiResponse = new ApiResponse();
		
		apiResponse.setMessage("welcome to e-commerce project");
		
		return apiResponse;
	}

}
