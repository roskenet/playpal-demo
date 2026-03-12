package de.zalando.demo.playpal.cucumber;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Map;

import org.springframework.http.ProblemDetail;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import de.zalando.demo.playpal.api.CreateTransferRequest;
import de.zalando.demo.playpal.api.TransferResponse;
import de.zalando.demo.playpal.domain.Account;
import de.zalando.demo.playpal.repository.AccountRepository;
import de.zalando.demo.playpal.repository.TransferRepository;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PaymentStepDefinitions {

	private static final String DEFAULT_CURRENCY = "EUR";

	private final AccountRepository accountRepository;
	private final TransferRepository transferRepository;
	private final TestRestTemplate restTemplate;
	private final ObjectMapper objectMapper = new ObjectMapper();
	private ResponseEntity<TransferResponse> latestTransferResponse;
	private ResponseEntity<ProblemDetail> latestProblemResponse;

	public PaymentStepDefinitions(
		AccountRepository accountRepository,
		TransferRepository transferRepository,
		TestRestTemplate restTemplate
	) {
		this.accountRepository = accountRepository;
		this.transferRepository = transferRepository;
		this.restTemplate = restTemplate;
	}

	@Given("The following accounts exist:")
	public void theFollowingAccountsExist(DataTable dataTable) {
		transferRepository.deleteAll();
		accountRepository.deleteAll();

		for (Map<String, String> row : dataTable.asMaps(String.class, String.class)) {
			accountRepository.save(
				new Account(
					row.get("Name"),
					Long.parseLong(row.get("Account Balance")),
					DEFAULT_CURRENCY
				)
			);
		}
	}

	@When("{word} transfers {long} to {word}")
	public void accountTransfersToAnother(String senderName, long amount, String recipientName) throws JsonProcessingException {
		Account sender = accountRepository.findByOwnerName(senderName).orElseThrow();
		Account recipient = accountRepository.findByOwnerName(recipientName).orElseThrow();

		ResponseEntity<String> response = restTemplate.postForEntity(
			"/api/transfers",
			new CreateTransferRequest(sender.getId(), recipient.getId(), amount, null),
			String.class
		);

		latestTransferResponse = null;
		latestProblemResponse = null;

		if (response.getStatusCode() == HttpStatus.CREATED) {
			TransferResponse transferResponse = readResponseBody(response.getBody(), TransferResponse.class);
			latestTransferResponse = ResponseEntity.status(response.getStatusCode()).body(transferResponse);
			assertNotNull(transferResponse);
			assertNotNull(transferResponse.transferId());
			return;
		}

		ProblemDetail problemDetail = readResponseBody(response.getBody(), ProblemDetail.class);
		latestProblemResponse = ResponseEntity.status(response.getStatusCode()).body(problemDetail);
	}

	@Then("The account balances are:")
	public void theAccountBalancesAre(DataTable dataTable) {
		for (Map<String, String> row : dataTable.asMaps(String.class, String.class)) {
			String ownerName = row.get("Name");
			long expectedBalance = Long.parseLong(row.get("Account Balance"));

			Account account = accountRepository.findByOwnerName(ownerName).orElseThrow();
			assertEquals(expectedBalance, account.getBalance(), "Balance mismatch for " + ownerName);
		}
	}

	@Then("The service call should answer with an error message {string}")
	public void theServiceCallShouldAnswerWithAnErrorMessage(String expectedMessage) {
		assertNull(latestTransferResponse, "Expected the transfer request to fail.");
		assertNotNull(latestProblemResponse, "Expected an error response.");
		assertEquals(HttpStatus.BAD_REQUEST, latestProblemResponse.getStatusCode());
		assertNotNull(latestProblemResponse.getBody());
		assertEquals(expectedMessage, latestProblemResponse.getBody().getDetail());
	}

	private <T> T readResponseBody(String body, Class<T> targetType) throws JsonProcessingException {
		assertNotNull(body, "Expected the service call to return a response body.");
		assertFalse(body.isBlank(), "Expected the service call to return a non-empty response body.");
		return objectMapper.readValue(body, targetType);
	}
}
