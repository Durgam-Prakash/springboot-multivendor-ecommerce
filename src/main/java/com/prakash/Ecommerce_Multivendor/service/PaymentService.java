package com.prakash.Ecommerce_Multivendor.service;

import java.util.Set;

import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.PaymentOrder;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.razorpay.PaymentLink;

public interface PaymentService {

	PaymentOrder createOrder(User user, Set<Order> orders) throws Exception;
	
	PaymentOrder getPaymentOrderById(Long orderId)throws Exception;
	
	PaymentOrder getPaymentOrderByPaymentId(String orderId)throws Exception;
	
	Boolean proceedPaymentOrder(PaymentOrder paymentOrder,String paymentId,String paymentLinkId) throws Exception;
	
	
	PaymentLink createRazorPaymentLink (User user, Long amount,Long orderId)throws Exception;
	
	String createStripePaymentLink (User user, Long amount,Long orderId)throws Exception;
	
	
	

}
