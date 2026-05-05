package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.WishList;

@Repository
public interface WishlistRepository extends JpaRepository<WishList, Long>{

	
	WishList findByuserId(Long userId);
}
 