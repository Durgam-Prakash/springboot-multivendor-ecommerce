package com.prakash.Ecommerce_Multivendor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.domain.USER_ROLE;
import com.prakash.Ecommerce_Multivendor.response.ApiResponse;
import com.prakash.Ecommerce_Multivendor.response.AuthResponse;
import com.prakash.Ecommerce_Multivendor.response.LoginOtpRequest;
import com.prakash.Ecommerce_Multivendor.response.LoginRequest;
import com.prakash.Ecommerce_Multivendor.response.SignupRequest;
import com.prakash.Ecommerce_Multivendor.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth") 
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;
	
	@PostMapping("/signup")
	public ResponseEntity<?> createUserHandler(@RequestBody SignupRequest request) throws Exception{
		
		String jwt = authService.createUser(request);
		
		AuthResponse response = new AuthResponse();
		response.setJwt(jwt);
		response.setMessage("register success");
		response.setRole(USER_ROLE.ROLE_CUSTOMER);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	
	@PostMapping("/sent/login-signup-otp")
	public ResponseEntity<?> sendOtpHandler(@RequestBody LoginOtpRequest request) throws Exception{
		
		 authService.sendLoginOtp(request.getEmail(),request.getRole());
		
		ApiResponse response = new ApiResponse();
		
		response.setMessage("Otp sent sucessfully ");
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?> loginHandler(@RequestBody LoginRequest request) throws Exception{
		
		AuthResponse authresponse = authService.signin(request);
		
		
		
		//authresponse.setMessage("Otp sent sucessfully ");
		 
		
		return ResponseEntity.status(HttpStatus.CREATED).body(authresponse);
	}

}
