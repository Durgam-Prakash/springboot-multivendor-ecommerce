package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.exception.ProductException;
import com.prakash.Ecommerce_Multivendor.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

	private final ProductService productService;
	
	@GetMapping("/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable Long productId) throws ProductException{
		
		Product product = productService.findByProductd(productId);
		return ResponseEntity.status(HttpStatus.OK).body(product);
	}
	
	
	
	@GetMapping("/{search}")
	public ResponseEntity<?> searchProduct(@RequestParam(required  = false) String query) throws ProductException{
		
		List<Product> products = productService.searchProducts(query);
		return ResponseEntity.status(HttpStatus.OK).body(products);
	}
	
	
	@GetMapping("/")
	public ResponseEntity<?> getAllProducts(@RequestParam(required = false) String category,
			                                @RequestParam(required = false) String brand, 
			                                @RequestParam(required = false) String color,
			                                @RequestParam(required = false) String size,
			                                @RequestParam(required = false) Integer minPrice,
			                                @RequestParam(required = false) Integer maxPrice,
			                                @RequestParam(required = false) Integer mnDiscount,
			                                @RequestParam(required = false) String sort,
			                                @RequestParam(required = false) String stock,
			                                @RequestParam(defaultValue = "0")Integer pageNumber){
		
		System.out.println("color p-----> " +pageNumber);
				
		
		Page<Product> allProducts = productService.getAllProducts(category, brand, color, size, minPrice, maxPrice, mnDiscount, sort, stock, pageNumber);
		
		return ResponseEntity.status(HttpStatus.OK).body(allProducts);
		
		
		
	}
	
}
