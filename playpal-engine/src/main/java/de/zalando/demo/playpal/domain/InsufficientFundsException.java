package de.zalando.demo.playpal.domain;

public class InsufficientFundsException extends RuntimeException {

	public InsufficientFundsException(String ownerName, long attemptedAmount, long currentBalance) {
		super("Account %s has insufficient funds for %d cents with balance %d cents."
			.formatted(ownerName, attemptedAmount, currentBalance));
	}
}
