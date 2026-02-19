package sv.com.quickticket.api.reservation.api;

import java.util.UUID;

public interface ReservationApi {
    UUID lockSeat(ReservationRequest request);
    void confirmReservationsByBookingId(UUID bookingId);
    //UUID lockGeneralAdmission(UUID showTimeId, UUID ticketTypeId, UUID userId);
}
