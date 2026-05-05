package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.SellerReport;

@Repository
public interface SellerReportRepository extends JpaRepository<SellerReport, Long>{

	SellerReport findBySellerId(Long sellerId);
	
}
 