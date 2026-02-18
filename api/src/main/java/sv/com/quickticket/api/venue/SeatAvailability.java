package sv.com.quickticket.api.venue;

import java.util.UUID;

public record SeatAvailability(
    UUID seatId,
    String rowName,
    Integer seatNumber,
    Boolean isBlocked,    // Bloqueo físico (mantenimiento)
    Boolean isAvailable   // ¿Está libre de reservas activas?
) {
}
