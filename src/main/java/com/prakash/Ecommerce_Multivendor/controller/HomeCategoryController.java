package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Home;
import com.prakash.Ecommerce_Multivendor.entity.HomeCategory;
import com.prakash.Ecommerce_Multivendor.service.HomeCategoryService;
import com.prakash.Ecommerce_Multivendor.service.HomeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/")
public class HomeCategoryController {
	
	private final HomeCategoryService homeCategoryService;
	private final HomeService homeService; 
	
	
	@PostMapping("/home/categories")
	public ResponseEntity<?> createHomeCategories(@RequestBody List<HomeCategory> homeCategories)throws Exception{
		
		List<HomeCategory> categories = homeCategoryService.createCategories(homeCategories);
		
		Home home = homeService.createHomePageData(categories);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(home); 
		
		
	}

	 
	
	
	@GetMapping("/home-category")
	public ResponseEntity<?> getHomeCategory()throws Exception{
		
		List<HomeCategory> categories = homeCategoryService.getAllCategories();
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(categories); 
		
	}
	
	
	
	@PatchMapping("/home-category/{id}")
	public ResponseEntity<?> updateHomeCategory(@PathVariable Long id,@RequestBody HomeCategory homeCategory)throws Exception{
		
		HomeCategory updatecategory = homeCategoryService.updateHomeCategory(homeCategory, id);
		
		
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(updatecategory); 
		
		
	}
	
	
	
	
	
}
