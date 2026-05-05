package com.prakash.Ecommerce_Multivendor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Deal;
import com.prakash.Ecommerce_Multivendor.response.ApiResponse;
import com.prakash.Ecommerce_Multivendor.service.DealService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/deals")
public class DealController {
	
	private final DealService dealService;
	
	@PostMapping("/")
	public ResponseEntity<?> createDeal(@RequestBody Deal deals)throws Exception{
		
		Deal createdDeals = dealService.createDeal(deals);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdDeals);
	}
	
	
	@PatchMapping("/{id}")
	public ResponseEntity<?> updateDeal(@PathVariable Long id, @RequestBody Deal deals)throws Exception{
		
		Deal updated = dealService.updateDeal(deals, id);
		return ResponseEntity.status(HttpStatus.CREATED).body(updated);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteDeal(@PathVariable Long id)throws Exception{
		
		dealService.deletedeal(id);
		
		ApiResponse res = new ApiResponse();
		res.setMessage("Deal Deleated");
		
		return ResponseEntity.status(HttpStatus.CREATED).body(res);
	}
	
	

}
