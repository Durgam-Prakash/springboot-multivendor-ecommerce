package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.exception.ProductException;
import com.prakash.Ecommerce_Multivendor.exception.SellerException;
import com.prakash.Ecommerce_Multivendor.response.CreateProductRequest;
import com.prakash.Ecommerce_Multivendor.service.ProductService;
import com.prakash.Ecommerce_Multivendor.service.SellerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sellers/products")
public class SellerProductController {
	
	private final ProductService productService;
	private final SellerService sellerService;
//	private final UserService userService;
//	private final CategoryService categoryService;

	
	
	@GetMapping("/")
	public ResponseEntity<?> getProductBySellerid(@RequestHeader("Authorization")String jwt)throws Exception{
		
		Seller seller = sellerService.getSellerProfile(jwt);
		
		List<Product> products = productService.getProductBySellerId(seller.getId());
		
		return ResponseEntity.status(HttpStatus.OK).body(products);
	}
	
	
	
	@PostMapping("/")
	public ResponseEntity<?> createProduct(@RequestBody CreateProductRequest request,@RequestHeader("Authorization")String jwt)throws Exception{
		
		Seller seller = sellerService.getSellerProfile(jwt);
		
		Product products = productService.createProduct(request, seller);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(products);
	}
	
	
	
	@DeleteMapping("/{productId}")
	public ResponseEntity<?> deleteProduct(@PathVariable Long productId){
		
		try {
			productService.deleteProduct(productId);
			return new ResponseEntity<>(HttpStatus.OK);
			
		} catch (ProductException e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			
		}
	}
	
	
	
	 
	
	
	@PutMapping("/{productId}")
	public ResponseEntity<?> updateProduct(@PathVariable Long productId,@RequestBody Product product){
		
		try {
			Product updatedProduct = productService.updateProduct(productId, product);
			return new ResponseEntity<>(updatedProduct,HttpStatus.OK);
			
		} catch (ProductException e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			
		}
	}
}
