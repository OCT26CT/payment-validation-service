package com.hulkhiretech.payment.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

	@Override
	public String createPayment(PaymentReq paymentDetails) {
		log.info("Creating payment with details: {}", paymentDetails);

		log.info("HMAC signature validation successful. Proceeding with payment processing.");

		return "HMAC signature validation successful. Payment request is accepted.";
	}

}
