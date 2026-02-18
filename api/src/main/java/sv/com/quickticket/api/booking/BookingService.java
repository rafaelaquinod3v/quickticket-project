package sv.com.quickticket.api.booking;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingMapper bookingMapper;
    private final ReservationMapper reservationMapper;

    @Transactional
    public Booking createBooking(UUID userId, List<ReservationRequest> requests) {
        UUID bookingId = UUID.randomUUID();
        List<BookingItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (ReservationRequest req : requests) {
            // 1. Intentar insertar la Reserva (El SQL atómico del Mapper evita el doble booking)
            Reservation res = Reservation.builder()
                    .id(UUID.randomUUID())
                    .showTimeId(req.getShowTimeId())
                    .seatId(req.getSeatId())
                    .ticketTypeId(req.getTicketTypeId())
                    .userId(userId)
                    .status("LOCKED")
                    .expiresAt(LocalDateTime.now().plusMinutes(10))
                    .build();

            int inserted = reservationMapper.insert(res);
            if (inserted == 0) {
                throw new IllegalStateException("El asiento ya no está disponible.");
            }

            // 2. Crear el item para el booking
            BookingItem item = BookingItem.builder()
                    .bookingId(bookingId)
                    .reservationId(res.getId())
                    .unitPrice(req.getPrice())
                    .subtotal(req.getPrice())
                    .build();
            items.add(item);
            total = total.add(item.getSubtotal());
        }

        // 3. Persistir el Booking (Aggregate Root)
        Booking booking = Booking.builder()
                .id(bookingId)
                .userId(userId)
                .totalAmount(total)
                .currency("USD")
                .status("PENDING_PAYMENT")
                .expirationTimer(LocalDateTime.now().plusMinutes(10))
                .build();

        bookingMapper.insertBooking(booking);
        // Aquí llamarías a un mapper para insertar los items masivamente
        return booking;
    }
}
