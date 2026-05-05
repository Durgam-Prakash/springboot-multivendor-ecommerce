package com.prakash.Ecommerce_Multivendor.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequest {
	
	private String fullName;
	private String email;
//	private String password;
//	private String mobile;
	private String otp;
	
	

}
