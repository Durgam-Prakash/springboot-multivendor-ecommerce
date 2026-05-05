package com.prakash.Ecommerce_Multivendor.service;

import java.util.List;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.Review;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.response.CreateReviewRequest;

public interface ReviewService {
	
	Review createReview(CreateReviewRequest req,User user,Product product)throws Exception;
	
	List<Review> getreviewByProductId(Long productId)throws Exception;
	
	Review updateReview(Long reviewId,String reviewTest,double rating,Long userId)throws Exception;
	
	void deleteReview(Long reviewId,Long userId)throws Exception;
	 
	Review getReviewById(Long reviewId) throws Exception;

}
