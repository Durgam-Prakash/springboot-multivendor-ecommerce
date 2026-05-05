package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.domain.HomeCategorySection;
import com.prakash.Ecommerce_Multivendor.entity.Deal;
import com.prakash.Ecommerce_Multivendor.entity.Home;
import com.prakash.Ecommerce_Multivendor.entity.HomeCategory;
import com.prakash.Ecommerce_Multivendor.repository.DealRepository;
import com.prakash.Ecommerce_Multivendor.service.HomeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService{
	
	private final DealRepository dealRepository;
	

	@Override
	public Home createHomePageData(List<HomeCategory> allCategories) {
		
		List<HomeCategory> gridCategories = allCategories.stream()
				.filter(category->category.getSection()== HomeCategorySection.GRID)
				.collect(Collectors.toList());
		
		
		List<HomeCategory> shopByCategories = allCategories.stream()
				.filter(category->category.getSection()== HomeCategorySection.SHOP_BY_CATEGORY)
				.collect(Collectors.toList());
		
		
		List<HomeCategory> electricCategories = allCategories.stream()
				.filter(category->category.getSection()== HomeCategorySection.ELECTRIC_CATEGORIES)
				.collect(Collectors.toList());
		
		
		List<HomeCategory> dealCategories = allCategories.stream()
				.filter(category->category.getSection()== HomeCategorySection.DEALS)
				.collect(Collectors.toList());
		
		
		List<Deal> createDeals = new ArrayList<>();
		
		if(dealRepository.findAll().isEmpty()) {
			List<Deal> deals = allCategories.stream()
					.filter(category -> category.getSection()== HomeCategorySection.DEALS)
					.map(category -> new Deal(null,10,category))
					.collect(Collectors.toList());
			
			createDeals = dealRepository.saveAll(deals);
			
		}
		else {
			createDeals= dealRepository.findAll();
		}
		
		Home home = new Home();
		home.setGrid(gridCategories);
		home.setShopByCategories(shopByCategories);
		home.setDeals(createDeals);
		home.setDealCategories(dealCategories);
				
		
		return home;
	}

}
