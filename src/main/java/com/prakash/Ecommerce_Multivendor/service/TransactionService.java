package com.prakash.Ecommerce_Multivendor.service;

import java.util.List;

import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.Transaction;

public interface TransactionService {

	
	Transaction createTransaction(Order order) throws Exception;
	
	List<Transaction> getTransactions( Seller seller)throws Exception;
	
	List<Transaction> getAllTransactions()throws Exception;
}
