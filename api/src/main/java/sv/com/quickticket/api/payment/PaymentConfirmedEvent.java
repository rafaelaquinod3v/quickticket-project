package sv.com.quickticket.api.payment;

import java.util.UUID;

public record PaymentConfirmedEvent(UUID bookingId, UUID userId) {
}
