package com.hulkhiretech.payment.service.impl;

import com.hulkhiretech.payment.service.interfaces.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

	@Override
	public String createPayment(String paymentDetails) {
		log.info("Creating payment with details: {}", paymentDetails);
		
		String response = "Payment created successfully with details: " + paymentDetails;

		log.info("Payment creation response: {}", response);
		return response;
	}
}
