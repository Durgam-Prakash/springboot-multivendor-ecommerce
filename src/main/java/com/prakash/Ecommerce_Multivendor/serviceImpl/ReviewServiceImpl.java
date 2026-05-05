package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.Review;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.repository.ReviewRepository;
import com.prakash.Ecommerce_Multivendor.response.CreateReviewRequest;
import com.prakash.Ecommerce_Multivendor.service.ReviewService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService{
	
	private final ReviewRepository reviewRepository;
	
	@Override
	public Review createReview(CreateReviewRequest req, User user, Product product) throws Exception {
		
		Review review = new Review();
		review.setUser(user);
		review.setProduct(product);
		review.setReviewText(req.getReviewText());
		review.setRating(req.getReviewRating());
		review.setProductImage(req.getProductImages());
		
		product.getReviews().add(review);
		return reviewRepository.save(review);
	}

	@Override
	public List<Review> getreviewByProductId(Long productId) throws Exception {
		
		return reviewRepository.findByProductId(productId);
	}

	@Override
	public Review updateReview(Long reviewId, String reviewTest, double rating, Long userId) throws Exception {
		
		Review review = getReviewById(reviewId);
		
		if(review.getUser().getId().equals(userId)) {
			
			review.setReviewText(reviewTest);
			review.setRating(rating);
			return reviewRepository.save(review) ;
		}
		
		throw new Exception("you can't update this review");
	}

	@Override
	public void deleteReview(Long reviewId, Long userId) throws Exception {
		
		Review review = getReviewById(reviewId);
		
		if(review.getUser().getId().equals(userId)) {
			throw new Exception("you can't delete this review");
		}
		
		reviewRepository.delete(review);
		
	}

	@Override
	public Review getReviewById(Long reviewId) throws Exception {
		
		return reviewRepository.findById(reviewId).orElseThrow(()->new Exception("Review not found"));
	}

}
