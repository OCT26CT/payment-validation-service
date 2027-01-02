package com.hulkhiretech.payment.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.constant.ValidatorRuleEnum;
import com.hulkhiretech.payment.pojo.PaymentReq;
import com.hulkhiretech.payment.service.impl.validator.ValidatorCheck1;
import com.hulkhiretech.payment.service.impl.validator.ValidatorCheck2;
import com.hulkhiretech.payment.service.interfaces.BusinessValidator;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaymentServiceImpl implements PaymentService {

	private final ApplicationContext applicationContext;

	@Value("${validator.rulelist}")
	private String ruleList;

	public PaymentServiceImpl(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}

	@Override
	public String createPayment(PaymentReq paymentDetails) {
		log.info("Creating payment with details: {}", paymentDetails);

		log.info("Validator rule list from properties: {}", ruleList);

		// split by comma separate and put this in list
		List<String> rules = List.of(ruleList.split(","));

		rules.forEach(rule -> {
			log.info("Validator rule : {}", rule);

			Class<? extends BusinessValidator> validatorClass = ValidatorRuleEnum
					.getValidatorClassByName(rule);
			BusinessValidator bean = applicationContext.getBean(validatorClass);
			log.info("Running validator: {} Bean Reference: {}", validatorClass.getSimpleName(), bean);

			bean.validate(paymentDetails);
			
		});

		log.info("All validation passed successfully. Proceeding with payment processing.");

		//TODO invoke the next microservice for actual payment 
		//invoke Stripe Provider Microservice

		return "All validations passed successfully. Payment request is accepted.";
	}

}
