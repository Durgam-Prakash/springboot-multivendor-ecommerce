package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.Review;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.response.ApiResponse;
import com.prakash.Ecommerce_Multivendor.response.CreateReviewRequest;
import com.prakash.Ecommerce_Multivendor.service.ProductService;
import com.prakash.Ecommerce_Multivendor.service.ReviewService;
import com.prakash.Ecommerce_Multivendor.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
public class ReviewController {
	
	private final ReviewService reviewService;
	private final UserService userService;
	private final ProductService productService;
	
	
	@GetMapping("/products/{productId}/reviews")
	public ResponseEntity<?> getReviewByProductId(@PathVariable Long productId) throws Exception{
		
		List<Review> reviews = reviewService.getreviewByProductId(productId);
		
		return ResponseEntity.status(HttpStatus.OK).body(reviews);
		
	}
	
	
	@PostMapping("/products/{productId}/reviews")
	public ResponseEntity<?> createReview(@RequestBody CreateReviewRequest req,
			@PathVariable Long productId,
			@RequestHeader("Authorization") String jwt) throws Exception {

		User user = userService.findUserByJwtToken(jwt);
		
		Product product = productService.findByProductd(productId);
		
		Review review = reviewService.createReview(req, user, product);

		return ResponseEntity.status(HttpStatus.CREATED).body(review);
	} 
	
	
	
	@PatchMapping("/reviews/{reviewId}")
	public ResponseEntity<?> updateReview(@RequestBody CreateReviewRequest req,
			                              @PathVariable Long reviewId,
			                              @RequestHeader("Authorization")String jwt) throws Exception {

		
		User user = userService.findUserByJwtToken(jwt);
		
		Review review = reviewService.updateReview(reviewId, req.getReviewText(),req.getReviewRating(), user.getId());
		
		//List<Review> reviews = reviewService.getreviewByProductId(reviewId);

		return ResponseEntity.status(HttpStatus.OK).body(review);
		
	}
	
	
	
	@DeleteMapping("/reviews/{reviewId}")
	public ResponseEntity<?> deleteReview(@PathVariable Long reviewId,
			                              @RequestHeader("Authorization")String jwt) throws Exception {

		
		User user = userService.findUserByJwtToken(jwt);
		
		reviewService.deleteReview(reviewId, user.getId());
		
		ApiResponse res = new ApiResponse();
		res.setMessage("Review Deleted Successfully"); 

		return ResponseEntity.status(HttpStatus.OK).body(res);
		
	}

}
