package com.prakash.Ecommerce_Multivendor.response;

import lombok.Data;

@Data
public class AddItemRequest {
	
	
	private String size;
	
	private int quantity;
	
	private Long productId;

}
