package com.hulkhiretech.payment.service.impl;

import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.interfaces.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

	@Override
	public String createPayment(PaymentReq paymentDetails) {
		log.info("Creating payment: {}", paymentDetails);
		
		String response = paymentDetails.toString(); // Placeholder for actual payment processing logic

		log.info("Payment creation response: {}", response);
		return response;
	}
}
