package com.hulkhiretech.payment.controller;

import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.interfaces.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/payments")
public class PaymentController {

	private final PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	@PostMapping
	public String createPayment(
			@RequestHeader("HMAC-Signature") String hmacSignature,
			@RequestBody PaymentReq paymentDetails) {
		log.info("Received HMAC-Signature: {}", hmacSignature);
		log.info("Received payment request: {}", paymentDetails);
		
		String response = paymentService.createPayment(paymentDetails, hmacSignature);
		
		log.info("Payment response: {}", response);
		return response;
	}
}
