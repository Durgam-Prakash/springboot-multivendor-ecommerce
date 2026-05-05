package com.prakash.Ecommerce_Multivendor.response;

import com.prakash.Ecommerce_Multivendor.domain.USER_ROLE;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
	
	private String jwt;
	private String message;
	private USER_ROLE role;
	
	
	

}
