package com.atlas.bank.atlas_bank.account.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@EqualsAndHashCode.Include
	private Long id;
	private String accountNumber;
	private String ownerName;
	private String email;
	private String type; //SAVINGS, CHECKING, etc.
	private BigDecimal balance;
	private String status; //ACTIVE, INACTIVE, CLOSED, etc.
	private LocalDateTime createdAt;
	
	
	@PrePersist
	public void prePersist() {
		this.createdAt = LocalDateTime.now();
		if (this.balance == null) this.balance = BigDecimal.ZERO;
		if (this.status == null) this.status = "ACTIVE";
	}
	
	
}
