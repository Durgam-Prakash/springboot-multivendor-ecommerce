package com.prakash.Ecommerce_Multivendor.serviceImpl;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.entity.WishList;
import com.prakash.Ecommerce_Multivendor.repository.WishlistRepository;
import com.prakash.Ecommerce_Multivendor.service.WishlistService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {
	
	private final WishlistRepository wishlistRepository;
	
	
	@Override
	public WishList createWishList(User user) throws Exception {
		
		WishList wishList = new WishList();
		wishList.setUser(user);
		
		return wishlistRepository.save(wishList);
	}

	@Override
	public WishList getWishlistByUserId(User user) throws Exception {
		
		WishList wishlist = wishlistRepository.findByuserId(user.getId());
		
		if(wishlist==null) {
			wishlist= createWishList(user);
		}
		
		return wishlist; 
	}

	@Override
	public WishList addProductToWishList(User user, Product product) throws Exception {
		
		WishList wishlist = getWishlistByUserId(user);
		
		if(wishlist.getProducts().contains(product)) {
			wishlist.getProducts().remove(product);
		}
		
		else {
			wishlist.getProducts().add(product);
		}
		return wishlistRepository.save(wishlist);
	}

}
