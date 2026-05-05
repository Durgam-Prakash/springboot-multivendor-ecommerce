package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.Transaction;
import com.prakash.Ecommerce_Multivendor.service.SellerService;
import com.prakash.Ecommerce_Multivendor.service.TransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions")
public class TransactionController {

	
	private final TransactionService transactionService;
	private final SellerService sellerService;
	
	
	
	
	@GetMapping("/seller")
    public ResponseEntity<?>  getTransctionBySeller(@RequestHeader ("Authorization") String jwt)throws Exception{
		
		Seller seller = sellerService.getSellerProfile(jwt);
		
		List<Transaction> transactions = transactionService.getTransactions(seller);
		
		return ResponseEntity.status(HttpStatus.OK).body(transactions);
	}
	
	@GetMapping("/")
    public ResponseEntity<?>  getAllTransctions()throws Exception{
		
		
		
		List<Transaction> transactions = transactionService.getAllTransactions();
		
		return ResponseEntity.status(HttpStatus.OK).body(transactions);
	}
	
	
	
	@PostMapping("/")
	public ResponseEntity<?>  createTransaction(@RequestBody Transaction transaction)throws Exception{
		
		Transaction transaction2 = transactionService.createTransaction(null);
		
		return ResponseEntity.status(HttpStatus.CREATED).body("");
	}
}
