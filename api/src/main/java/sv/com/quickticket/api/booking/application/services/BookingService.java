package sv.com.quickticket.api.booking.application.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sv.com.quickticket.api.booking.api.BookingApi;
import sv.com.quickticket.api.booking.api.BookingDTO;
import sv.com.quickticket.api.booking.api.BookingItemDTO;
import sv.com.quickticket.api.booking.domain.model.Booking;
import sv.com.quickticket.api.booking.infrastructure.persistance.mapper.BookingMapper;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class BookingService implements BookingApi {

    private final BookingMapper bookingMapper;

    @Override
    public BookingDTO findByIdWithItems(UUID bookingId) {
        Booking booking = bookingMapper.findFullBookingById(bookingId);

        List<BookingItemDTO> items = booking.getItems().stream().map(b -> new BookingItemDTO(
            b.getId(),
            b.getBookingId(),
            b.getReservationId(),
            b.getUnitPrice(),
            b.getSubtotal()
        )).toList();

        return new BookingDTO(
            booking.getId(),
            booking.getUserId(),
            booking.getTotalAmount(),
            booking.getCurrency(),
            booking.getStatus(),
            booking.getExpirationTimer(),
            items
        );
    }

    @Override
    public BookingDTO findByIdWithoutItems(UUID id) {
        Booking booking = bookingMapper.findById(id);
        return new BookingDTO(
            booking.getId(),
            booking.getUserId(),
            booking.getTotalAmount(),
            booking.getCurrency(),
            booking.getStatus(),
            booking.getExpirationTimer(),
            null
        );
    }

    @Override
    public void markAsPaid(UUID id) {
        bookingMapper.updateStatus(id, "PAID");
    }
}
