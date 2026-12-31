package com.hulkhiretech.payment.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.interfaces.HmacSha256Service;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

	private final ObjectMapper objectMapper;
	private final HmacSha256Service hmacSha256Service;

	public PaymentServiceImpl(ObjectMapper objectMapper, HmacSha256Service hmacSha256Service) {
		this.objectMapper = objectMapper;
		this.hmacSha256Service = hmacSha256Service;
	}

	@Override
	public String createPayment(PaymentReq paymentDetails, String incomingHmacSignature) {
		log.info("Creating payment with details: {}", paymentDetails);
		log.info("Received HMAC-Signature: {}", incomingHmacSignature);

		hmacSha256Service.verifySignature(convertPaymentReqToJson(paymentDetails), incomingHmacSignature); // Verify HMAC-SHA256 signature

		log.info("Incoming HMAC-Signature: {}", incomingHmacSignature);

		
		log.info("HMAC signature validation successful. Proceeding with payment processing.");

		return "HMAC signature validation successful. Payment request is accepted.";
	}

	public String convertPaymentReqToJson(PaymentReq paymentReq) {
		try {
			String jsonString = objectMapper.writeValueAsString(paymentReq);
			log.info("Converted PaymentReq to JSON: {}", jsonString);
			return jsonString;
		} catch (Exception e) {
			log.error("Error converting PaymentReq to JSON", e);
			throw new RuntimeException("Failed to convert PaymentReq to JSON", e);
		}
	}

	@GetMapping("/{id}")
	public String getPayment(@PathVariable String paymentId) {
		log.info("Receiving request to get payment details for ID: {}", paymentId);

		String response = "Payment details for ID: " + paymentId;
		log.info("Returning response: {}", response);
		
		return response;
	}
}
