package com.prakash.Ecommerce_Multivendor.service;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.entity.WishList;

public interface WishlistService {

	WishList createWishList(User user) throws Exception;
	WishList getWishlistByUserId(User user)throws Exception;
	WishList addProductToWishList(User user,Product product)throws Exception; 
}
