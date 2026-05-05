package com.prakash.Ecommerce_Multivendor.service;

import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.SellerReport;

public interface SellerReportService {

	
	SellerReport getSellerReport(Seller seller) throws Exception;
	
	SellerReport updateSellerReport(SellerReport sellerReport)throws Exception;
	
}
