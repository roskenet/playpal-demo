package de.zalando.demo.playpal.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;

@Entity
@Table(name = "accounts", uniqueConstraints = @UniqueConstraint(name = "uk_accounts_owner_name", columnNames = "owner_name"))
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "owner_name", nullable = false)
	private String ownerName;

	@Column(nullable = false)
	private long balance;

	@Column(nullable = false, length = 3)
	private String currency;

	@Version
	@Column(nullable = false)
	private long version;

	protected Account() {
	}

	public Account(String ownerName, long balance, String currency) {
		this.ownerName = ownerName;
		this.balance = balance;
		this.currency = currency;
	}

	public Long getId() {
		return id;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public long getBalance() {
		return balance;
	}

	public String getCurrency() {
		return currency;
	}

	public void debit(long amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Transfer amount must be greater than zero.");
		}

		if (balance < amount) {
			throw new InsufficientFundsException(ownerName, amount, balance);
		}

		balance -= amount;
	}

	public void credit(long amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Transfer amount must be greater than zero.");
		}

		balance += amount;
	}
}
