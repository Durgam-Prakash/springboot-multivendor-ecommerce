package com.prakash.Ecommerce_Multivendor.service;

import com.prakash.Ecommerce_Multivendor.entity.User;

public interface UserService {

	
	 User findUserByJwtToken(String Jwt)throws Exception;
	
	 User findUserByEmail(String email) throws Exception;
	
	
}
