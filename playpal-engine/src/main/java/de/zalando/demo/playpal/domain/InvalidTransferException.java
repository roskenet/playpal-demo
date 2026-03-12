package de.zalando.demo.playpal.domain;

public class InvalidTransferException extends RuntimeException {

	public InvalidTransferException(String message) {
		super(message);
	}
}
