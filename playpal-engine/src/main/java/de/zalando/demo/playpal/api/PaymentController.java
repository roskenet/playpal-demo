package de.zalando.demo.playpal.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.zalando.demo.playpal.service.PaymentService;
import de.zalando.demo.playpal.service.TransferReceipt;

@RestController
@RequestMapping("/api/transfers")
public class PaymentController {

	private final PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	@PostMapping
	public ResponseEntity<TransferResponse> createTransfer(@RequestBody CreateTransferRequest request) {
		TransferReceipt receipt = paymentService.transfer(
			request.fromAccountId(),
			request.toAccountId(),
			request.amount() == null ? 0L : request.amount(),
			request.reference()
		);

		return ResponseEntity.status(HttpStatus.CREATED)
			.body(
				new TransferResponse(
					receipt.transferId(),
					receipt.fromAccountId(),
					receipt.toAccountId(),
					receipt.amount(),
					receipt.currency(),
					receipt.status()
				)
			);
	}
}
