package sv.com.quickticket.api.booking.application.commands;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.reservation.api.ReservationApi;
import sv.com.quickticket.api.reservation.api.ReservationRequest;
import sv.com.quickticket.api.booking.domain.events.BookingCreatedEvent;
import sv.com.quickticket.api.booking.domain.model.Booking;
import sv.com.quickticket.api.booking.domain.model.BookingItem;
import sv.com.quickticket.api.booking.infrastructure.persistance.mapper.BookingMapper;
import java.util.List;
import java.util.UUID;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingCommandHandler {

    private final BookingMapper bookingMapper;
    private final ReservationApi reservationApi;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public UUID handle(CreateBookingCommand command) {

        UUID reservationId = reservationApi.lockSeat(new ReservationRequest(
            command.userId(),
            command.showTimeId(),
            command.ticketTypeId(),
            command.seatId()
        ));
        // 2. Crear la cabecera del Booking (Aggregate Root)
        UUID bookingId = UUID.randomUUID();

        BookingItem item = BookingItem.builder()
                .id(UUID.randomUUID())
                .bookingId(bookingId)
                .reservationId(reservationId) // El ID de la reserva que acabas de crear
                .unitPrice(command.price())
                .subtotal(command.price())
                .build();

        List<BookingItem> itemList = List.of(item);

        Booking booking = Booking.builder()
                .id(bookingId)
                .userId(command.userId())
                .totalAmount(command.price()) // Aquí podrías re-validar el precio contra la DB
                .items(itemList)
                .currency("USD")
                .status("PENDING_PAYMENT")
                .expirationTimer(LocalDateTime.now().plusMinutes(10))
                .build();

        bookingMapper.insertBooking(booking);

        bookingMapper.insertBookingItems(itemList);

        // 3. Publicar Evento para Modulith
        // Esto se guarda en la tabla de eventos y se dispara tras el commit de la transacción
        eventPublisher.publishEvent(new BookingCreatedEvent(bookingId, booking.getUserId()));

        return bookingId;
    }
}
