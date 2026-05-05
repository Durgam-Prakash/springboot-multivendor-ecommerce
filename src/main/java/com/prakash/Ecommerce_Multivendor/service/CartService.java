package com.prakash.Ecommerce_Multivendor.service;

import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.CartItem;
import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.User;

public interface CartService {
	
	public CartItem addItemCart(User user,Product product,String size,int quantity)throws Exception;

	public Cart findUserCart(User user) throws Exception;
	
}
