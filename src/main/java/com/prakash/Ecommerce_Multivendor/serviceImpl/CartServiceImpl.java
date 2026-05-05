package com.prakash.Ecommerce_Multivendor.serviceImpl;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.CartItem;
import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.exception.ProductException;
import com.prakash.Ecommerce_Multivendor.repository.CartItemRepository;
import com.prakash.Ecommerce_Multivendor.repository.CartRepository;
import com.prakash.Ecommerce_Multivendor.service.CartService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
	
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;

	@Override
	public CartItem addItemCart(User user, Product product, String size, int quantity) throws Exception {
		
		Cart cart = findUserCart(user);
		
		CartItem isPresent = cartItemRepository.findByCartAndProductAndSize(cart, product, size);
		
		if(isPresent==null) {
			
			CartItem cartItem = new CartItem();
			
			cartItem.setProduct(product);
			cartItem.setQuantity(quantity);
			cartItem.setUserId(user.getId());
			
			cartItem.setSize(size);
			cartItem.setCart(cart);
			int totalPrice =quantity * product.getSellingPrice();
			cartItem.setSellingPrice(totalPrice);
			cartItem.setMrpPrice(quantity * product.getMrpPrice());
			
			
			cart.getCartItems().add(cartItem);
			 
			return cartItemRepository.save(cartItem);
			
		}
		
		return isPresent;
	}

	@Override
	public Cart findUserCart(User user) throws Exception {
		
		Cart cart = cartRepository.findByUserId(user.getId());
		
		int totalPrice =0;
		int totalDiscountedPrice=0;
		int totalItem =0;
		
		
		for(CartItem cartItem : cart.getCartItems()  ) {
			
			totalPrice+=cartItem.getMrpPrice();
			totalDiscountedPrice+=cartItem.getSellingPrice();
			totalItem += cartItem.getQuantity();
		}
		
		cart.setTotalMrpPrice(totalPrice);
		cart.setTotalItem(totalItem);
		cart.setTotalSellingPrice(totalDiscountedPrice);

		cart.setDiscount(calculateDiscountPercentage(totalPrice,totalDiscountedPrice));
		//cart.setTotalItem(totalItem);
		
		
		
		return cart;
	}
	
	
	private int calculateDiscountPercentage(int mrpPrice, int sellingPrice)throws ProductException {
		if(mrpPrice<=0) {
			throw new IllegalArgumentException("Actual price must be greater than 0");
			//return 0;
		}
		
		double discount = mrpPrice-sellingPrice;
		double discountPercentage = (discount/mrpPrice)*100;
		return (int)discountPercentage;
	}

}
