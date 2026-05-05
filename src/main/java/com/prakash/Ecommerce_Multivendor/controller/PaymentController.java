package com.prakash.Ecommerce_Multivendor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.PaymentOrder;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.SellerReport;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.response.ApiResponse;
import com.prakash.Ecommerce_Multivendor.response.PaymentLinkResponse;
import com.prakash.Ecommerce_Multivendor.service.PaymentService;
import com.prakash.Ecommerce_Multivendor.service.SellerReportService;
import com.prakash.Ecommerce_Multivendor.service.SellerService;
import com.prakash.Ecommerce_Multivendor.service.TransactionService;
import com.prakash.Ecommerce_Multivendor.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payment")
public class PaymentController {
	
	private final PaymentService paymentService;
	private final UserService userService;
	private final SellerService sellerService;
	private final SellerReportService sellerReportService;
	private final TransactionService transactionService;
	
	@GetMapping("/api/payment/{paymentId}")
	public ResponseEntity<?> paymentSuccessHandler(@PathVariable String paymnetId,
			                                       @RequestParam String paymentLinkId,
			                                       @RequestHeader ("Authorization") String jwt)throws Exception{
		
		
		
		User user = userService.findUserByJwtToken(jwt);
		
		PaymentLinkResponse paymentLinkResponse;
		 
		PaymentOrder paymentOrder = paymentService.getPaymentOrderById(null);
		
		boolean paymentSuccess = paymentService.proceedPaymentOrder(paymentOrder, paymnetId, paymentLinkId);
		
		if(paymentSuccess) {
			
			for(Order order : paymentOrder.getOrders()) {
			
				transactionService.createTransaction(order);
				Seller seller = sellerService.getSellerById(order.getSellerId());
				SellerReport report = sellerReportService.getSellerReport(seller);
				report.setTotalOrders(report.getTotalOrders()+1);
				//report.setTotalEarning(report.getTotalEarning()+order.getTotalSellingPrice());
				report.setTotalSales(report.getTotalSales()+order.getOrderItems().size());
				sellerReportService.updateSellerReport(report);
			}
			
		}
		
		ApiResponse res = new ApiResponse();
		res.setMessage("Payment successfull");
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body(res);
	}

}
