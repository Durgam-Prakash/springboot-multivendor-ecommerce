package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.Set;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.domain.PaymentOrderStatus;
import com.prakash.Ecommerce_Multivendor.domain.PaymentStatus;
import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.PaymentOrder;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.repository.OrderRepository;
import com.prakash.Ecommerce_Multivendor.repository.PaymentOrderRepository;
import com.prakash.Ecommerce_Multivendor.service.PaymentService;
import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
	
	private final PaymentOrderRepository paymentOrderRepository;
	private final OrderRepository orderRepository;
	
	private String apiKey = "apiKey";
	private String apiSecret = "apiSecret";
	private String stripeSecretKey = "stripeSecretKey";
	
	@Override
	public PaymentOrder createOrder(User user, Set<Order> orders) throws Exception {
		
		//Long amount = orders.stream().mapToDouble(Order::getTotalSellingPrice).sum();
		
		
		Long amount = (long) orders.stream().mapToDouble(Order::getTotalSellingPrice).sum();
		
		PaymentOrder paymentOrder = new PaymentOrder();
		
		paymentOrder.setAmount(amount);
		paymentOrder.setUser(user);
		paymentOrder.setOrders(orders);
		return paymentOrderRepository.save(paymentOrder);
	}

	@Override
	public PaymentOrder getPaymentOrderById(Long orderId) throws Exception {
		
		return paymentOrderRepository.findById(orderId).orElseThrow(
				  ()->new Exception("payment order not found"));
	}

	@Override
	public PaymentOrder getPaymentOrderByPaymentId(String orderId) throws Exception {
		
		
		PaymentOrder paymentOrder = paymentOrderRepository.findByPaymentLinkId(orderId);

		if (paymentOrder == null) {
			throw new Exception("payment order not found with provided payment link id");
		}

		return paymentOrder;
	}

	@Override
	public Boolean proceedPaymentOrder(PaymentOrder paymentOrder, String paymentId, String paymentLinkId)
			throws Exception {
		
		
		if(paymentOrder.getPaymentOrderStatus().equals(PaymentOrderStatus.PENDING)) {
			
			RazorpayClient razorpay = new RazorpayClient(apiKey,apiSecret);
			
			Payment payment = razorpay.payments.fetch(paymentId);
			
			String status = payment.get("status");
			
			if(status.equals("captured")) {
				
				Set<Order> orders = paymentOrder.getOrders();
				
				for(Order order : orders) {
					order.setPaymentStatus(PaymentStatus.COMPLETED);
					orderRepository.save(order);
				}
				paymentOrder.setPaymentOrderStatus(PaymentOrderStatus.SUCCESS);
				paymentOrderRepository.save(paymentOrder);
				return true;
			}
			
			paymentOrder.setPaymentOrderStatus(PaymentOrderStatus.FAILED);
			paymentOrderRepository.save(paymentOrder);
			return false;
		}
		
		return false;
	}

	@Override
	public PaymentLink createRazorPaymentLink(User user, Long amount, Long orderId) throws Exception {
		
		
		 amount =  amount * 100;
		 
		 try {
			 
			 RazorpayClient razorpay = new RazorpayClient(apiKey,apiSecret);
			 
			 JSONObject paymentLinkRrequest = new JSONObject();
			 paymentLinkRrequest.put("amount",amount);
			 paymentLinkRrequest.put("currency", "INR");
			 
			 JSONObject customer = new JSONObject();
			 customer.put("name", user.getFullName());
			 customer.put("email", user.getEmail());
			 
			 paymentLinkRrequest.put("customer", customer);
			 
			 
			 
			 JSONObject notify = new JSONObject();
			 
			 notify.put("email", true);
			 
			 paymentLinkRrequest.put("notify", notify);
			 
			 paymentLinkRrequest.put("callback_url", "http://localhost:3000/payment-success/" +orderId);
			 
			 paymentLinkRrequest.put("calback_method", "get");
			 
			 PaymentLink paymentLink = razorpay.paymentLink.create(paymentLinkRrequest);
			 
			 String paymentLinkUrl =  paymentLink.get("short_url");
			 
			 String paymentLinkId = paymentLink.get("id");
			 
			 return paymentLink;
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
			throw new RazorpayException(e.getMessage());
		}
		
		 
	}

	@Override
	public String createStripePaymentLink(User user, Long amount, Long orderId) throws Exception {
		
		Stripe.apiKey = stripeSecretKey;
		
		SessionCreateParams params = SessionCreateParams.builder()
				.addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
				.setMode(SessionCreateParams.Mode.PAYMENT)
				.setSuccessUrl("http://localhost:3000/payment-success/" +orderId)
				.setCancelUrl("http://localhost:3000/payment-cancel")
				.addLineItem(SessionCreateParams.LineItem.builder()
						.setQuantity(1L)
						.setPriceData(SessionCreateParams.LineItem.PriceData.builder()
								.setCurrency("usd")
								.setUnitAmount(amount*100)
								.setProductData(SessionCreateParams.LineItem.PriceData.ProductData
										.builder().setName("praaksh bazar payment")
										.build()
								).build()
								).build()
						).build();
		
		Session session = Session.create(params);
		
		
		return session.getUrl();
	}

}
