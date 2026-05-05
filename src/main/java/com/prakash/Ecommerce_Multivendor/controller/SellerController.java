package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.domain.AccountStatus;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.SellerReport;
import com.prakash.Ecommerce_Multivendor.entity.VerificationCode;
import com.prakash.Ecommerce_Multivendor.exception.SellerException;
import com.prakash.Ecommerce_Multivendor.repository.VerificationCodeRepository;
import com.prakash.Ecommerce_Multivendor.response.AuthResponse;
import com.prakash.Ecommerce_Multivendor.response.LoginRequest;
import com.prakash.Ecommerce_Multivendor.service.AuthService;
import com.prakash.Ecommerce_Multivendor.service.SellerReportService;
import com.prakash.Ecommerce_Multivendor.service.SellerService;
import com.prakash.Ecommerce_Multivendor.serviceImpl.EmailService;
import com.prakash.Ecommerce_Multivendor.util.OtpUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sellers")
public class SellerController {
	
	private final SellerService sellerService;
	private final AuthService authService;
	private final EmailService emailService;
	private final SellerReportService sellerReportService;

	private final VerificationCodeRepository verificationCodeRepository;
	
	
	
	

	
	
	@PostMapping("/login")
	public ResponseEntity<?> loginSeller(@RequestBody LoginRequest request) throws Exception{
		
		String otp = request.getOtp();
		String email = request.getEmail();
				
		request.setEmail("seller_" + email);
		
		AuthResponse authResponse = authService.signin(request);
		
		
		return ResponseEntity.status(HttpStatus.OK).body(authResponse);
	}
	
	
	
	@PatchMapping("/verify/{otp}")
	public ResponseEntity<?> verifySellerEmail(@PathVariable String otp) throws Exception {
		
		VerificationCode verificationCode = verificationCodeRepository.findByOtp(otp);
		
		if(verificationCode == null || verificationCode.getOtp().equals(otp)) {
			throw new Exception("Wrong Otp");
		}
		
		Seller seller = sellerService.verifyEmail(verificationCode.getEmail(), otp);
		
		return ResponseEntity.status(HttpStatus.OK).body(seller); 
	}
	
 
	@PostMapping()
	public ResponseEntity<?> createSeller(@RequestBody Seller seller) throws Exception{
		
		Seller savedSeller = sellerService.createSeller(seller);
		String otp = OtpUtil.generateOtp();
		
		VerificationCode verificationCode = new VerificationCode();
		verificationCode.setOtp(otp);
		verificationCode.setEmail(seller.getEmail());
		verificationCodeRepository.save(verificationCode);
		
		String subject = "prakash bazar verification code";
		String text = "welcome to prakash bazar , verify your account by using this link";
		String frondend_url = "http://localhost:3000/verify-seller/";
		
		emailService.sendVerificationOtpEmail(seller.getEmail(), verificationCode.getOtp(), subject, text + frondend_url);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(savedSeller); 
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getSellerById(@PathVariable Long id)throws SellerException{
		
		Seller seller = sellerService.getSellerById(id);
		
		return ResponseEntity.status(HttpStatus.OK).body(seller);
	}
	
	
	
	@GetMapping("/profile")
	public ResponseEntity<?> getSellerByJwt(@RequestHeader ("Authorization")String jwt)throws Exception{
		
		//String email = jwtProvider.getEmailFromJwtToken(jwt);
		
		Seller seller = sellerService.getSellerProfile(jwt);
		
		return ResponseEntity.status(HttpStatus.OK).body(seller);
	}
	
	
	@GetMapping("/report")
	public ResponseEntity<?> getSellerReport(@RequestHeader ("Authorization")String jwt)throws Exception{
		
		//String email = jwtProvider.getEmailFromJwtToken(jwt);
		
		Seller seller = sellerService.getSellerProfile(jwt);
		
		SellerReport report = sellerReportService.getSellerReport(seller) ;
		
		return ResponseEntity.status(HttpStatus.OK).body(report);
	}
	
	
	@GetMapping("/")
	public ResponseEntity<?> getAllSellers(@RequestParam(required  = false) AccountStatus status ){
		
		List<Seller> sellers = sellerService.getAllSellers(status);
		
		return ResponseEntity.status(HttpStatus.OK).body(sellers);
		
	}
	
	
	@PatchMapping("/")
	public ResponseEntity<?> updateSeller(@RequestHeader("Authorization") String jwt, @RequestBody Seller seller)throws Exception{
		
		
		Seller profile = sellerService.getSellerProfile(jwt);
		Seller updateSeller = sellerService.updateSeller(profile.getId(), seller);
		
		return ResponseEntity.status(HttpStatus.OK).body(updateSeller);
	}
	
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteSeller(@PathVariable Long id) throws Exception {

		sellerService.deleteSeller(id);

		return ResponseEntity.status(HttpStatus.OK).body("");
	}
	
	

}
