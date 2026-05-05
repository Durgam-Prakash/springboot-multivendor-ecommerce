package com.prakash.Ecommerce_Multivendor.service;

import java.util.List;

import com.prakash.Ecommerce_Multivendor.entity.Deal;

public interface DealService {
	
	List<Deal> getDeals()throws Exception;
	
	Deal createDeal(Deal deal)throws Exception;
	
	Deal updateDeal(Deal deal,Long id)throws Exception;
	
	void deletedeal(Long id) throws Exception;
	
	

}
