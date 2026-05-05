package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart,Long>{
	
	Cart findByUserId(Long id);
 
}
 