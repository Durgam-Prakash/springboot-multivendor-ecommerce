package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.Transaction;
import com.prakash.Ecommerce_Multivendor.repository.SellerRepository;
import com.prakash.Ecommerce_Multivendor.repository.TransactionRepository;
import com.prakash.Ecommerce_Multivendor.service.TransactionService;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService{
	
	private final TransactionRepository transactionRepository;
	private final SellerRepository sellerRepository;
	
	@Override
	public Transaction createTransaction(Order order) throws Exception {
		
		Seller seller = sellerRepository.findById(order.getSellerId()).get();
		Transaction transaction = new Transaction();
		transaction.setSeller(seller);
		transaction.setCustomer(order.getUser());
		transaction.setOrder(order);
		
		
		return transactionRepository.save(transaction);
	}

	@Override
	public List<Transaction> getTransactions(Seller seller) throws Exception {
		
		
		
		return transactionRepository.findBySellerId(seller.getId());
	}

	@Override
	public List<Transaction> getAllTransactions() throws Exception {
		
		return transactionRepository.findAll();
	}

}
