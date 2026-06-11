package com.atlas.bank.atlas_bank.transaction.service.fee;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class SavingsFeeCalculator implements FeeCalculator {

	private static final String ACCOUNT_TYPE = "SAVINGS";
	private static final BigDecimal FEE_PERCENTAGE = new BigDecimal("0.01"); // 1% fee

	public boolean supports(String accountType) {
		return ACCOUNT_TYPE.equalsIgnoreCase(accountType);
	}

	public BigDecimal calculateFee(BigDecimal amount) {
		return amount.multiply(FEE_PERCENTAGE);
	}

}
