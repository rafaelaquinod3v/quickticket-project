package sv.com.quickticket.api.payment;

import java.util.UUID;

public record ConfirmPaymentCommand(
    UUID bookingId,
    String paymentMethod,
    String externalTransactionId
) {
}
