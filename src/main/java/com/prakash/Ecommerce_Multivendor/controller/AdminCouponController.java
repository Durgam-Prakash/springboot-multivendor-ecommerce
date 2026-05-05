package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.Coupon;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.service.CartService;
import com.prakash.Ecommerce_Multivendor.service.CouponService;
import com.prakash.Ecommerce_Multivendor.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coupons")
public class AdminCouponController {
	
	
	private final CouponService couponService;
	
	private final UserService userService;
	
	private final CartService cartService;
	
	@PostMapping("/apply")
	public ResponseEntity<?> applyCoupon(@RequestParam String apply,
			                             @RequestParam String code,
			                             @RequestParam double orderValue,
			                             @RequestHeader ("Authorization")String jwt)throws Exception{
		
		
		User user = userService.findUserByJwtToken(jwt);
		
		Cart cart;
		
		if(apply.equals("true")) {
			cart = couponService.applyCoupon(code, orderValue, user);
		}
		else {
			
			cart = couponService.removeCoupon(code,user);
		}
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(cart); 
	}
	
	
	@PostMapping("/admin/create")
	public ResponseEntity<?> createCoupon(@RequestBody Coupon coupon)throws Exception{
		
		Coupon createdCoupon = couponService.createCoupon(coupon);
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body(createdCoupon);
	}
	
	
	
	@DeleteMapping("/admin/delete/{id}")
	public ResponseEntity<?> deleteCoupon(@PathVariable Long id)throws Exception{
		
		couponService.deleteCoupon(id);
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body("Coupon Deleted Successfully");
	}
	
	
	@GetMapping("/admin/all")
	public ResponseEntity<?> getAllCoupons() throws Exception{
		
		List<Coupon> allCoupons = couponService.findAllCoupons();
		
		return ResponseEntity.status(HttpStatus.OK).body(allCoupons);
	} 
	
	

}
