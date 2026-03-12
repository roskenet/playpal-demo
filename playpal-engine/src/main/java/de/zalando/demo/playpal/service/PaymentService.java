package de.zalando.demo.playpal.service;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import de.zalando.demo.playpal.domain.Account;
import de.zalando.demo.playpal.domain.AccountNotFoundException;
import de.zalando.demo.playpal.domain.CurrencyMismatchException;
import de.zalando.demo.playpal.domain.InvalidTransferException;
import de.zalando.demo.playpal.domain.Transfer;
import de.zalando.demo.playpal.domain.TransferStatus;
import de.zalando.demo.playpal.repository.AccountRepository;
import de.zalando.demo.playpal.repository.TransferRepository;

@Service
public class PaymentService {

	private final AccountRepository accountRepository;
	private final TransferRepository transferRepository;

	public PaymentService(AccountRepository accountRepository, TransferRepository transferRepository) {
		this.accountRepository = accountRepository;
		this.transferRepository = transferRepository;
	}

	@Transactional
	public TransferReceipt transfer(Long fromAccountId, Long toAccountId, long amount, String reference) {
		if (fromAccountId == null || toAccountId == null) {
			throw new InvalidTransferException("Both source and target account ids are required.");
		}

		if (fromAccountId.equals(toAccountId)) {
			throw new InvalidTransferException("Source and target accounts must be different.");
		}

		if (amount <= 0) {
			throw new InvalidTransferException("Transfer amount must be greater than zero.");
		}

		Account fromAccount = accountRepository.findById(fromAccountId)
			.orElseThrow(() -> new AccountNotFoundException(fromAccountId));
		Account toAccount = accountRepository.findById(toAccountId)
			.orElseThrow(() -> new AccountNotFoundException(toAccountId));

		if (!fromAccount.getCurrency().equals(toAccount.getCurrency())) {
			throw new CurrencyMismatchException(fromAccount.getCurrency(), toAccount.getCurrency());
		}

		fromAccount.debit(amount);
		toAccount.credit(amount);

		Transfer transfer = transferRepository.save(
			new Transfer(
				fromAccount,
				toAccount,
				amount,
				fromAccount.getCurrency(),
				reference,
				TransferStatus.COMPLETED,
				Instant.now()
			)
		);

		return new TransferReceipt(
			transfer.getId(),
			fromAccount.getId(),
			toAccount.getId(),
			transfer.getAmount(),
			transfer.getCurrency(),
			transfer.getStatus()
		);
	}
}
