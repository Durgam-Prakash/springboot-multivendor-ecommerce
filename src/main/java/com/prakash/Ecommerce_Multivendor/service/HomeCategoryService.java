package com.prakash.Ecommerce_Multivendor.service;

import java.util.List;

import com.prakash.Ecommerce_Multivendor.entity.HomeCategory;

public interface HomeCategoryService {
	
	
	HomeCategory createHomeCategory(HomeCategory homeCategory)throws Exception;
	
	List<HomeCategory> createCategories(List<HomeCategory> homeCategories) throws Exception; 
	
	HomeCategory updateHomeCategory(HomeCategory homeCategory,Long id)throws Exception;
	
	List<HomeCategory> getAllCategories() throws Exception;
	
	

}
