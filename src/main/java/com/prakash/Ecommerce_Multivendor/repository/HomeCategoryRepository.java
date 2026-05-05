package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.HomeCategory;

@Repository
public interface HomeCategoryRepository extends JpaRepository<HomeCategory, Long>{
	

}
