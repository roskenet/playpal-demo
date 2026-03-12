package de.zalando.demo.playpal.domain;

public class AccountNotFoundException extends RuntimeException {

	public AccountNotFoundException(Long accountId) {
		super("Account %d was not found.".formatted(accountId));
	}
}
