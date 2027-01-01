package com.hulkhiretech.payment.service.impl;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.interfaces.BusinessValidator;
import com.hulkhiretech.payment.service.impl.validator.ValidatorCheck1;
import com.hulkhiretech.payment.service.impl.validator.ValidatorCheck2;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

	private final ApplicationContext applicationContext;

	public PaymentServiceImpl(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}

	@Override
	public String createPayment(PaymentReq paymentDetails) {
		log.info("Creating payment with details: {}", paymentDetails);

		List<Class<? extends BusinessValidator>> validators = List.of(ValidatorCheck1.class, ValidatorCheck2.class);
		validators.forEach(validator -> {
			BusinessValidator bean =  applicationContext.getBean(validator);
			log.info("Running validator: {} Bean Reference: {}", validator.getSimpleName(), bean);
			bean.validate(paymentDetails);
		});

		log.info("HMAC signature validation successful. Proceeding with payment processing.");

		return "HMAC signature validation successful. Payment request is accepted.";
	}

}
