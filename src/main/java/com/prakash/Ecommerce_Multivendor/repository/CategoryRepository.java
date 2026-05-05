package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{
	
	Category findByCategoryId(String categoryId);

}
