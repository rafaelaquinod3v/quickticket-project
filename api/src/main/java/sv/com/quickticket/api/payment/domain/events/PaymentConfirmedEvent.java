package sv.com.quickticket.api.payment.domain.events;

import java.util.UUID;

public record PaymentConfirmedEvent(UUID bookingId, UUID userId) {
}
