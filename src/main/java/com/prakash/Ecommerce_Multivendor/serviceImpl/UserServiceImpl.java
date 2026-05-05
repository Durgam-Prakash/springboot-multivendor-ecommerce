package com.prakash.Ecommerce_Multivendor.serviceImpl;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.congif.JwtProvider;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.repository.UserRepository;
import com.prakash.Ecommerce_Multivendor.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	private final JwtProvider jwtProvider;

	@Override
	public User findUserByJwtToken(String Jwt) throws Exception {
		
		String email = jwtProvider.getEmailFromJwtToken(Jwt);
		User user = this.findUserByEmail(email);
		if(user==null) {
			throw new Exception("User not found with email - " + email);
		}
		return user;
	}

	@Override
	public User findUserByEmail(String email) throws Exception {
		
		User user = userRepository.findByEmail(email);
		
		if(user==null) {
			throw new Exception("User not found with email - " + email);
		}
		return user;
	}

}
