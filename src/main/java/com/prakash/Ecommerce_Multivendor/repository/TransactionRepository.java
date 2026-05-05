package com.prakash.Ecommerce_Multivendor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.Transaction;

@Repository
public interface TransactionRepository  extends JpaRepository<Transaction, Long>{
	
	List<Transaction> findBySellerId(Long sellerId);

}
