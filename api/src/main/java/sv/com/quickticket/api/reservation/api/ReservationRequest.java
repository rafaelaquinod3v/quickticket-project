package sv.com.quickticket.api.reservation.api;

import java.util.UUID;

public record ReservationRequest(
    UUID userId,
    UUID showTimeId,
    UUID ticketTypeId,
    UUID seatId
) {}
