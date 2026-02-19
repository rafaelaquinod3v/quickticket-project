package sv.com.quickticket.api.sales.web;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TicketResponse(
    UUID ticketId,
    String eventName,
    LocalDateTime eventDate,
    String ticketNumber,
    String qrCode,
    BigDecimal price,
    boolean isValidated
) {
}
