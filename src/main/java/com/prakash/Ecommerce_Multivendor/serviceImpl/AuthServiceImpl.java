package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.congif.JwtProvider;
import com.prakash.Ecommerce_Multivendor.domain.USER_ROLE;
import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.entity.VerificationCode;
import com.prakash.Ecommerce_Multivendor.repository.CartRepository;
import com.prakash.Ecommerce_Multivendor.repository.SellerRepository;
import com.prakash.Ecommerce_Multivendor.repository.UserRepository;
import com.prakash.Ecommerce_Multivendor.repository.VerificationCodeRepository;
import com.prakash.Ecommerce_Multivendor.response.AuthResponse;
import com.prakash.Ecommerce_Multivendor.response.LoginRequest;
import com.prakash.Ecommerce_Multivendor.response.SignupRequest;
import com.prakash.Ecommerce_Multivendor.service.AuthService;
import com.prakash.Ecommerce_Multivendor.util.OtpUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final CartRepository cartRepository;
	private final JwtProvider jwtProvider;
	private final VerificationCodeRepository verificationCodeRepository;
	private final EmailService emailService;
	private final CustomUserServiceImpl customUserService;
	private final SellerRepository sellerRepository;
	
	

	@Override
	public String createUser(SignupRequest request) throws Exception{
		
//		String SIGNING_PREFIX="signing_";
//		
//		
//		if(request.getEmail())
		
		VerificationCode  verificationCode = verificationCodeRepository.findByEmail(request.getEmail());
		
		if(verificationCode==null || !verificationCode.getOtp().equals(request.getOtp())) {
			throw new Exception("wrong OTP...");
		}
		
		
		User user = userRepository.findByEmail(request.getEmail());
		
		if(user==null) {
			
			User createdUser = new User();
			
			createdUser.setEmail(request.getEmail());
			createdUser.setFullName(request.getFullName());
			createdUser.setMobile("9876543210");
			createdUser.setRole(USER_ROLE.ROLE_CUSTOMER);
			createdUser.setPassword(passwordEncoder.encode(request.getOtp()));
			
			user= userRepository.save(createdUser);
			
			Cart cart = new Cart();
			cart.setUser(user);
			cartRepository.save(cart);
			
		}
		
		List<GrantedAuthority> authorities = new ArrayList<>();
		authorities.add(new SimpleGrantedAuthority(USER_ROLE.ROLE_CUSTOMER.toString()));
		
		Authentication authentication = new UsernamePasswordAuthenticationToken(request.getEmail(),null, authorities);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		return jwtProvider.generateToken(authentication);
	}
	
	
	
	
	

	@Override
	public void sendLoginOtp(String email, USER_ROLE role) throws Exception {

		String SIGNING_PREFIX = "signing_";
		String SELLER_PREFIX = "seller_";

		if (email.startsWith(SIGNING_PREFIX)) {

			email = email.substring(SIGNING_PREFIX.length());

			if (role.equals(USER_ROLE.ROLE_SELLER)) {

				Seller seller = sellerRepository.findByEmail(email);

				if (seller == null) {
					throw new Exception("seller not found");
				}

			} else { 

				System.out.println("email " + email);
				User user = userRepository.findByEmail(email);

				if (user == null) {
					throw new Exception("User not exists with provided by email");
				}
			}

		}

		VerificationCode isExists = verificationCodeRepository.findByEmail(email);

		if (isExists != null) {
			verificationCodeRepository.delete(isExists);
		}

		String otp = OtpUtil.generateOtp();

		VerificationCode verificationCode = new VerificationCode();
		verificationCode.setOtp(otp);
		verificationCode.setEmail(email);

		verificationCodeRepository.save(verificationCode);

		String subject = "Praksh bazar login/signup OTP";
		String text = "your login/signup otp is - " + otp;

		emailService.sendVerificationOtpEmail(email, otp, subject, text);

	}
	
	
	

	@Override
	public AuthResponse signin(LoginRequest request) {
		
		String username = request.getEmail();
		String otp = request.getOtp();
		
		
		Authentication authentication =  authenticate(username,otp);
		
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		String token  = jwtProvider.generateToken(authentication);
		
		AuthResponse authResponse = new AuthResponse();
		
		authResponse.setMessage("Login success");
		authResponse.setJwt(token);
		
		
		Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
		String rolename = authorities.isEmpty()?null : authorities.iterator().next().getAuthority();
		
		authResponse.setRole(USER_ROLE.valueOf(rolename));
		
		return authResponse;
	}

	private Authentication authenticate(String username, String otp) {
		
		
		UserDetails userDetails = customUserService.loadUserByUsername(username);
		
		
		//
		 String SELLER_PREFIX = "seller_";
		
		if (username.startsWith(SELLER_PREFIX)) {

			username = username.substring(SELLER_PREFIX.length());
		}
		//
		
		if(userDetails==null) {
			throw new BadCredentialsException("invalid user name or password");
		}
		
		VerificationCode verificationCode =  verificationCodeRepository.findByEmail(username);
		
		if(verificationCode==null || !verificationCode.getOtp().equals(otp)) {
			throw new BadCredentialsException("wrong otp");
		}
		return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
	}
 
}
