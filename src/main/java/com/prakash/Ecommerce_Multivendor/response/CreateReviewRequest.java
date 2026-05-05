package com.prakash.Ecommerce_Multivendor.response;

import java.util.List;

import lombok.Data;

@Data
public class CreateReviewRequest {
	
	
	private String reviewText;
	private double reviewRating;
	private List<String> productImages;

}
