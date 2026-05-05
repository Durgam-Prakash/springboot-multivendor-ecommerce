package com.prakash.Ecommerce_Multivendor.service;

import com.prakash.Ecommerce_Multivendor.domain.USER_ROLE;
import com.prakash.Ecommerce_Multivendor.response.AuthResponse;
import com.prakash.Ecommerce_Multivendor.response.LoginRequest;
import com.prakash.Ecommerce_Multivendor.response.SignupRequest;

public interface AuthService {
	
	String createUser(SignupRequest request) throws Exception;
	
	void sendLoginOtp(String email,USER_ROLE role) throws Exception;
	
	AuthResponse signin(LoginRequest request);

}
