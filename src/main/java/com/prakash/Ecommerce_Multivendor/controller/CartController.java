package com.prakash.Ecommerce_Multivendor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.CartItem;
import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.response.AddItemRequest;
import com.prakash.Ecommerce_Multivendor.response.ApiResponse;
import com.prakash.Ecommerce_Multivendor.service.CartItemService;
import com.prakash.Ecommerce_Multivendor.service.CartService;
import com.prakash.Ecommerce_Multivendor.service.ProductService;
import com.prakash.Ecommerce_Multivendor.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {

	private final CartService cartService;
	
	private final CartItemService cartItemService;
	
	private final UserService userService;
	
	private final ProductService productService;
	
	
	@GetMapping
	public ResponseEntity<?> findUserCartHandler(@RequestHeader("Authorization")String jwt)throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		Cart cart = cartService.findUserCart(user);
		System.out.println("cart - " + cart.getUser().getEmail());
		
		 
		return ResponseEntity.status(HttpStatus.OK).body(cart);
	}
	
	
	@PutMapping("/add")
	public ResponseEntity<?> addItemCart(@RequestBody AddItemRequest req,@RequestHeader("Authorization")String jwt )throws Exception{
	
		
		User user = userService.findUserByJwtToken(jwt);
		
		Product product = productService.findByProductd(req.getProductId());
		
		CartItem item = cartService.addItemCart(user, product, req.getSize(), req.getQuantity());
		
		ApiResponse res = new ApiResponse();
		res.setMessage("Item added to cart Successfully");
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(item);
	}
	
	
	@DeleteMapping("/item/{cartItemId}")
	public ResponseEntity<?> deleteCartItemHandler(@PathVariable Long cartItemId,@RequestHeader("Authorization")String jwt )throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		cartItemService.removeCartItem(user.getId(), cartItemId);
		
		ApiResponse res = new ApiResponse();
		res.setMessage("Item removed from cart Successfully");
		
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}
	
	
	
	@PutMapping("/item/{cartItemId}")
    public ResponseEntity<?> updateCartItemHandler(@PathVariable Long cartItemId,@RequestBody CartItem cartItem, @RequestHeader("Authorization")String jwt )throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		CartItem updateCartItem = null;
		
		if(cartItem.getQuantity()>0) {
			updateCartItem=cartItemService.updateCartItem(user.getId(), cartItemId, cartItem);
			
		}
		 
		return ResponseEntity.status(HttpStatus.OK).body(updateCartItem);
	
	}
}


