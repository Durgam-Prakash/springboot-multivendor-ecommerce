package com.prakash.Ecommerce_Multivendor.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.prakash.Ecommerce_Multivendor.entity.Product;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.exception.ProductException;
import com.prakash.Ecommerce_Multivendor.response.CreateProductRequest;

public interface ProductService {
	
	public Product createProduct(CreateProductRequest req, Seller seller)throws ProductException;
	public void deleteProduct(Long produtId)throws ProductException;
	public Product updateProduct(Long productId, Product product)throws ProductException;
	Product findByProductd(Long productId) throws ProductException;
	
	List<Product> searchProducts(String query);
	public Page<Product> getAllProducts(String category,String brand, String colors,String sizes, Integer minPrice,Integer maxPrice,Integer minDiscount,String sort,String stock,Integer pageNumber);

	List<Product> getProductBySellerId(Long sellerId);
	
}
