package de.zalando.demo.playpal.service;

import de.zalando.demo.playpal.domain.TransferStatus;

public record TransferReceipt(
	Long transferId,
	Long fromAccountId,
	Long toAccountId,
	long amount,
	String currency,
	TransferStatus status
) {
}
