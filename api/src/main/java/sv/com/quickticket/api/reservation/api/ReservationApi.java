package sv.com.quickticket.api.reservation.api;

import java.util.UUID;

public interface ReservationApi {
    UUID lockSeat(UUID showTimeId, UUID seatId, UUID ticketTypeId, UUID userId);
    UUID lockGeneralAdmission(UUID showTimeId, UUID ticketTypeId, UUID userId);
}
