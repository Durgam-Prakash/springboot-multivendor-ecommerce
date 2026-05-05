package com.prakash.Ecommerce_Multivendor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.entity.WishList;
import com.prakash.Ecommerce_Multivendor.service.ProductService;
import com.prakash.Ecommerce_Multivendor.service.UserService;
import com.prakash.Ecommerce_Multivendor.service.WishlistService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/wishlist")
public class WishlistController {
	
	
	private final WishlistService wishlistService;
	private final ProductService productService;
	private final UserService userService;
	
	
	
	@PostMapping("/create")
	public ResponseEntity<?> createWishlist(@RequestBody User user)throws Exception{
		
		
		WishList wishList = wishlistService.createWishList(user);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(wishList);
	}
	
	
	
	@GetMapping("/")
	public ResponseEntity<?> getWishlistByUserId(@RequestHeader ("Authorization") String jwt)throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		WishList wishlistByUserId = wishlistService.getWishlistByUserId(user);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(wishlistByUserId);
	}
	
	
	@PostMapping("/add-product/{productId}")
	public ResponseEntity<?>addProductToWishList(@PathVariable Long productId,@RequestHeader ("Authorization") String jwt)throws Exception{
		
		Product byProductId = productService.findByProductd(productId);
		User user = userService.findUserByJwtToken(jwt);
		
		WishList updateList = wishlistService.addProductToWishList(user, byProductId);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(updateList);
	}
	
	
	
	 
	

}
