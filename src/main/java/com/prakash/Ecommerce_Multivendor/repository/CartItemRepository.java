package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.CartItem;
import com.prakash.Ecommerce_Multivendor.entity.Product;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	
	CartItem findByCartAndProductAndSize(Cart cart,Product product,String size);
}
