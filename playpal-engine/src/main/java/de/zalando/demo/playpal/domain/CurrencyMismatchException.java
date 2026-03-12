package de.zalando.demo.playpal.domain;

public class CurrencyMismatchException extends RuntimeException {

	public CurrencyMismatchException(String sourceCurrency, String targetCurrency) {
		super("Transfers require matching currencies, but got %s and %s.".formatted(sourceCurrency, targetCurrency));
	}
}
