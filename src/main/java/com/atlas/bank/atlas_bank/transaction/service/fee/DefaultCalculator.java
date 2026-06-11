package com.atlas.bank.atlas_bank.transaction.service.fee;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class DefaultCalculator implements FeeCalculator {

	public boolean supports(String accountType) {
		return true; // Default calculator supports all account types
	}

	public BigDecimal calculateFee(BigDecimal amount) {
		return BigDecimal.ZERO; // No fee for unsupported account types
	}

}
