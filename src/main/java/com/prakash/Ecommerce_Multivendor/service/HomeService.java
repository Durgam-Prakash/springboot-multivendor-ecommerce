package com.prakash.Ecommerce_Multivendor.service;

import java.util.List;

import com.prakash.Ecommerce_Multivendor.entity.Home;
import com.prakash.Ecommerce_Multivendor.entity.HomeCategory;

public interface HomeService {

	Home createHomePageData(List<HomeCategory> allCategories);

}
