package sv.com.quickticket.api.booking.api;

import java.util.UUID;

public interface BookingApi {
    BookingDTO findByIdWithItems(UUID bookingId);
    BookingDTO findByIdWithoutItems(UUID id);
    void markAsPaid(UUID id);
}
