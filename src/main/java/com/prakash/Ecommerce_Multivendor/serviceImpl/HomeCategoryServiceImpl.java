package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.entity.HomeCategory;
import com.prakash.Ecommerce_Multivendor.repository.HomeCategoryRepository;
import com.prakash.Ecommerce_Multivendor.service.HomeCategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HomeCategoryServiceImpl implements HomeCategoryService {
	
	private final HomeCategoryRepository homeCategoryRepository;

	@Override
	public HomeCategory createHomeCategory(HomeCategory homeCategory) throws Exception {
		
		return homeCategoryRepository.save(homeCategory);
	}

	@Override
	public List<HomeCategory> createCategories(List<HomeCategory> homeCategories) throws Exception {
		if(homeCategoryRepository.findAll().isEmpty()) {
			return homeCategoryRepository.saveAll(homeCategories);
		}
		
		return homeCategoryRepository.findAll();
	}

	@Override
	public HomeCategory updateHomeCategory(HomeCategory homeCategory, Long id) throws Exception {
		
		HomeCategory existingCategory = homeCategoryRepository.findById(id)
				.orElseThrow(()-> new Exception("Category not found"));
		
		if(homeCategory.getImage() !=null) {
			existingCategory.setImage(homeCategory.getImage());
		}
		
		if(homeCategory.getCategoryId() != null) {
			existingCategory.setCategoryId(homeCategory.getCategoryId());
		}
		
		return homeCategoryRepository.save(existingCategory) ;
	}
 
	@Override
	public List<HomeCategory> getAllCategories() throws Exception {
		
		return homeCategoryRepository.findAll();
	}

}
