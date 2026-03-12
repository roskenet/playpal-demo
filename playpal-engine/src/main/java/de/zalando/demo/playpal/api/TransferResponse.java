package de.zalando.demo.playpal.api;

import de.zalando.demo.playpal.domain.TransferStatus;

public record TransferResponse(
	Long transferId,
	Long fromAccountId,
	Long toAccountId,
	long amount,
	String currency,
	TransferStatus status
) {
}
