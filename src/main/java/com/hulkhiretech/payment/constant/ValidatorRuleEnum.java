package com.hulkhiretech.payment.constant;

import com.hulkhiretech.payment.service.impl.validator.ValidatorCheck1;
import com.hulkhiretech.payment.service.impl.validator.ValidatorCheck2;
import com.hulkhiretech.payment.service.interfaces.BusinessValidator;

public enum ValidatorRuleEnum {
	CHECK1("CHECK1", ValidatorCheck1.class),
	CHECK2("CHECK2", ValidatorCheck2.class);

	private final String validatorName;
	private final Class<? extends BusinessValidator> validatorClass;

	ValidatorRuleEnum(String validatorName, Class<? extends BusinessValidator> validatorClass) {
		this.validatorName = validatorName;
		this.validatorClass = validatorClass;
	}

	public String getValidatorName() {
		return validatorName;
	}

	public Class<? extends BusinessValidator> getValidatorClass() {
		return validatorClass;
	}

	public static Class<? extends BusinessValidator> getValidatorClassByName(String validatorName) {
		for (ValidatorRuleEnum rule : values()) {
			if (rule.validatorName.equals(validatorName)) {
				return rule.validatorClass;
			}
		}
		throw new RuntimeException("No validator found for name: " + validatorName);
	}
}
