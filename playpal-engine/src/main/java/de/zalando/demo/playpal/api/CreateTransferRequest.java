package de.zalando.demo.playpal.api;

public record CreateTransferRequest(
	Long fromAccountId,
	Long toAccountId,
	Long amount,
	String reference
) {
}
