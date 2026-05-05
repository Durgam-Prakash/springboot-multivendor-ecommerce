package com.prakash.Ecommerce_Multivendor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.domain.AccountStatus;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.service.SellerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AdminController {
	
	private final SellerService sellerService;
	
	
	@PatchMapping("/seller/{id}/status/{status}")
	public ResponseEntity<?> updateSellerStatus(@PathVariable Long id,@PathVariable AccountStatus status)throws Exception{
		
	
		Seller updateSeller = sellerService.updateSellerAccountStatus(id, status);
		
		
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(updateSeller); 
		
		
	}
}
