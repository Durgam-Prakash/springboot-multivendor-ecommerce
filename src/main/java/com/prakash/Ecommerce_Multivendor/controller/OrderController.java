package com.prakash.Ecommerce_Multivendor.controller;

import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.Ecommerce_Multivendor.domain.PaymentMethod;
import com.prakash.Ecommerce_Multivendor.entity.Address;
import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.OrderItem;
import com.prakash.Ecommerce_Multivendor.entity.PaymentOrder;
import com.prakash.Ecommerce_Multivendor.entity.Seller;
import com.prakash.Ecommerce_Multivendor.entity.SellerReport;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.repository.PaymentOrderRepository;
import com.prakash.Ecommerce_Multivendor.response.PaymentLinkResponse;
import com.prakash.Ecommerce_Multivendor.service.CartService;
import com.prakash.Ecommerce_Multivendor.service.OrderService;
import com.prakash.Ecommerce_Multivendor.service.PaymentService;
import com.prakash.Ecommerce_Multivendor.service.SellerReportService;
import com.prakash.Ecommerce_Multivendor.service.SellerService;
import com.prakash.Ecommerce_Multivendor.service.UserService;
import com.razorpay.PaymentLink;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
	
	
	private final OrderService orderService;
	
	private final UserService userService;
	
	private final CartService cartService;
	
	private final SellerService sellerService;
	
	private final SellerReportService sellerReportService;
	
	private final PaymentService paymentService;
	private final PaymentOrderRepository paymentOrderRepository;
	
	
	
	@PostMapping("/")
	public ResponseEntity<?> createOrderHandler(@RequestBody Address shippingAddress,
			                                   @RequestParam PaymentMethod paymentMethod,
			                                   @RequestHeader("Authorization")String jwt)throws Exception{
		
		
		User user = userService.findUserByJwtToken(jwt);
		Cart cart = cartService.findUserCart(user);
		
		Set<Order> orders =  orderService.createOrder(user, shippingAddress, cart);
		
		PaymentOrder paymentOrder = paymentService.createOrder(user,orders);
		
		PaymentLinkResponse res = new PaymentLinkResponse();
		
		if(paymentMethod.equals(PaymentMethod.RAZORPAY)) {
			
			PaymentLink payment = paymentService.createRazorPaymentLink(user,
					paymentOrder.getAmount(), paymentOrder.getId());
			
			String paymentUrl = payment.get("short_url");
			String paymentUrlId = payment.get("id");
			
			res.setPayment_link_url(paymentUrl);
			
			paymentOrder.setPaymentLinkId(paymentUrlId);
			paymentOrderRepository.save(paymentOrder);
		}
		
		else {
			String paymentUrl = paymentService.createStripePaymentLink(user,
					paymentOrder.getAmount(),
					paymentOrder.getId()) ;
			
			res.setPayment_link_url(paymentUrl);
		}
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body(res);
	}
	
	
	
	@GetMapping("/")
	public ResponseEntity<?> usersOrderistoryHandler( @RequestHeader("Authorization")String jwt)throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		List<Order> orders = orderService.usersOrderHistory(user.getId());
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(orders);
		
		
	}
	
	
	@GetMapping("/{orderId}")
	public ResponseEntity<?> getOrderById(@PathVariable Long orderId, @RequestHeader("Authorization")String jwt)throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		Order orders = orderService.findOrderById(orderId);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(orders);
		
		
	}
	
	
	
	
	@GetMapping("/item{orderItemId}")
	public ResponseEntity<?> getOrderItemById(@PathVariable Long orderItemId, @RequestHeader("Authorization")String jwt)throws Exception{
		
		System.out.println("-------Controller  ");
		User user = userService.findUserByJwtToken(jwt);
		
		OrderItem orderItems = orderService.getOrderItemById(orderItemId);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(orderItems);
		
		
	}
	
	
	
	
	@PutMapping("/{orderId}/cancel")
	public ResponseEntity<?> cancelOrder(@PathVariable Long orderId, @RequestHeader("Authorization")String jwt)throws Exception{
		
		
		User user = userService.findUserByJwtToken(jwt);
		
		Order order = orderService.cancelOrder(orderId, user);
		
		Seller seller = sellerService.getSellerById(order.getSellerId());
		SellerReport report = sellerReportService.getSellerReport(seller);
		
		report.setCancelOrders(report.getCancelOrders()+1);
		
		//report.setTotalRefunds(report.getTotalRefunds()+order.getTotalSellingPrice());
		
		sellerReportService.updateSellerReport(report);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(order);
		
		
	}
	
	
	

}
