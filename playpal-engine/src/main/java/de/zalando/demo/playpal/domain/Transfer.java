package de.zalando.demo.playpal.domain;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transfers")
public class Transfer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "from_account_id", nullable = false, updatable = false)
	private Account fromAccount;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "to_account_id", nullable = false, updatable = false)
	private Account toAccount;

	@Column(nullable = false, updatable = false)
	private long amount;

	@Column(nullable = false, length = 3, updatable = false)
	private String currency;

	@Column(updatable = false)
	private String reference;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, updatable = false)
	private TransferStatus status;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	protected Transfer() {
	}

	public Transfer(
		Account fromAccount,
		Account toAccount,
		long amount,
		String currency,
		String reference,
		TransferStatus status,
		Instant createdAt
	) {
		this.fromAccount = fromAccount;
		this.toAccount = toAccount;
		this.amount = amount;
		this.currency = currency;
		this.reference = reference;
		this.status = status;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public Account getFromAccount() {
		return fromAccount;
	}

	public Account getToAccount() {
		return toAccount;
	}

	public long getAmount() {
		return amount;
	}

	public String getCurrency() {
		return currency;
	}

	public String getReference() {
		return reference;
	}

	public TransferStatus getStatus() {
		return status;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
}
