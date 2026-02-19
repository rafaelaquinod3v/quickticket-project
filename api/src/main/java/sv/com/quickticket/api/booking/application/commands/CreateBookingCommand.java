package sv.com.quickticket.api.booking.application.commands;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Representa la intención de realizar una reserva.
 * Es inmutable y transporta los datos necesarios desde el Controller al Handler.
 */
public record CreateBookingCommand(
    UUID userId,
    UUID showTimeId,
    UUID seatId,       // Puede ser null si es entrada general
    UUID ticketTypeId,
    BigDecimal price
) {
}
