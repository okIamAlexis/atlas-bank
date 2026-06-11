package com.atlas.bank.atlas_bank.transaction.controller;

import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.atlas.bank.atlas_bank.transaction.service.ITransactionQueryService;
import com.atlas.bank.atlas_bank.transaction.service.ITransferService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

	private final ITransferService transferService;
	private final ITransactionQueryService transactionQueryService;
	
	
	@PostMapping("/transfer")
	public ResponseEntity<?> transfer(@RequestParam Long fromId, 
									  @RequestParam Long toId, 
									  @RequestParam BigDecimal amount) {
		try {
			
			return ResponseEntity.ok(transferService.execute(fromId, toId, amount));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}
	
	@GetMapping("/{id}/transactions")
	public ResponseEntity<?> getTransactions(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(transactionQueryService.getByAccountId(id));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}
	
}
