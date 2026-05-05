package com.prakash.Ecommerce_Multivendor.response;

import com.prakash.Ecommerce_Multivendor.domain.USER_ROLE;

import lombok.Data;

@Data
public class LoginOtpRequest {

	
	private String email;
	private String otp;
	private USER_ROLE role; 
}
