package sv.com.quickticket.api.catalog.application.queries;

import java.util.UUID;

public record SeatAvailability(
    UUID seatId,
    String rowName,
    Integer seatNumber,
    Boolean isBlocked,    // Bloqueo físico (mantenimiento)
    Boolean isAvailable   // ¿Está libre de reservas activas?
) {
}
