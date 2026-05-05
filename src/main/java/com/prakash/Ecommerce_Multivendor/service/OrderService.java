package com.prakash.Ecommerce_Multivendor.service;

import java.util.List;
import java.util.Set;

import com.prakash.Ecommerce_Multivendor.domain.OrderStatus;
import com.prakash.Ecommerce_Multivendor.entity.Address;
import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.OrderItem;
import com.prakash.Ecommerce_Multivendor.entity.User;

public interface OrderService {
	
	
	
	Set<Order> createOrder(User user,Address shippingAddress,Cart cart)throws Exception;
	
	Order findOrderById(Long id)throws Exception;
	
	List<Order> usersOrderHistory(Long userId) throws Exception;
	
	List<Order> sellersOrder(Long sellerId) throws Exception;
	
	Order updateOrderStatus(Long orderId,OrderStatus orderStatus)throws Exception;
	
	Order cancelOrder(Long orderId,User user)throws Exception;
	
	OrderItem getOrderItemById(Long id) throws Exception;
	

}
