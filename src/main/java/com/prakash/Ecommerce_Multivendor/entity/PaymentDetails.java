package com.prakash.Ecommerce_Multivendor.entity;

import com.prakash.Ecommerce_Multivendor.domain.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDetails {

	
	private String paymentId;
	private String razorpayPaymnetLinkId;
	private String razorpayPaymnetLinkReferenceId;
	private String razorpayPaymnetLinkStatus;
	private String razorpayPaymnetIdZWSP;
	private PaymentStatus status;
	
	
	
}
