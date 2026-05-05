package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.Coupon;

@Repository
public interface CouponRepository  extends JpaRepository<Coupon, Long>{
	
	Coupon findByCode(String code);

}
