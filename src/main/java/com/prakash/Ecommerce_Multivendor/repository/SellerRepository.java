package com.prakash.Ecommerce_Multivendor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.domain.AccountStatus;
import com.prakash.Ecommerce_Multivendor.entity.Seller;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {
	
	Seller findByEmail(String email);
	
	List<Seller> findByAccountStatus(AccountStatus accountStatus);

}
