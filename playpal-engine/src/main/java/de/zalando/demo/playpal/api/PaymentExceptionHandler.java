package de.zalando.demo.playpal.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import de.zalando.demo.playpal.domain.AccountNotFoundException;
import de.zalando.demo.playpal.domain.CurrencyMismatchException;
import de.zalando.demo.playpal.domain.InsufficientFundsException;
import de.zalando.demo.playpal.domain.InvalidTransferException;

@RestControllerAdvice
public class PaymentExceptionHandler {

	@ExceptionHandler(AccountNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	ProblemDetail handleAccountNotFound(AccountNotFoundException exception) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
	}

	@ExceptionHandler(InsufficientFundsException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	ProblemDetail handleInsufficientFunds() {
		return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Insufficient funds");
	}

	@ExceptionHandler({
		CurrencyMismatchException.class,
		InvalidTransferException.class,
		IllegalArgumentException.class
	})
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	ProblemDetail handleBadRequest(RuntimeException exception) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
	}
}
