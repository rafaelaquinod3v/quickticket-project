package sv.com.quickticket.api.booking.application.commands;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.reservation.api.ReservationApi;
import sv.com.quickticket.api.reservation.domain.model.Reservation;
import sv.com.quickticket.api.reservation.infrastructure.persistance.mapper.ReservationMapper;
import sv.com.quickticket.api.booking.domain.events.BookingCreatedEvent;
import sv.com.quickticket.api.booking.domain.model.Booking;
import sv.com.quickticket.api.booking.domain.model.BookingItem;
import sv.com.quickticket.api.booking.infrastructure.persistance.mapper.BookingMapper;
import sv.com.quickticket.api.catalog.EventMapper;

import java.util.List;
import java.util.UUID;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingCommandHandler {

    private final BookingMapper bookingMapper;
   // private final ReservationMapper reservationMapper;
    private final ReservationApi reservationApi;
    private final EventMapper eventMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public UUID handle(CreateBookingCommand command) {
/*        Reservation res = null;
        // 1. Lógica para Asiento Numerado vs General
        if (command.seatId() != null) {
            // Caso Numerado: El Mapper SQL protege contra duplicados (WHERE NOT EXISTS)
            res = Reservation.builder()
                    .id(UUID.randomUUID())
                    .showTimeId(command.showTimeId())
                    .seatId(command.seatId())
                    .ticketTypeId(command.ticketTypeId())
                    .userId(command.userId())
                    .status("LOCKED")
                    .expiresAt(LocalDateTime.now().plusMinutes(10))
                    .build();

            int inserted = reservationMapper.insert(res);
            if (inserted == 0) {
                throw new IllegalStateException("Asiento no disponible o ya reservado.");
            }
        } else {
            // Caso General: Descontar stock atómicamente en show_times
            int updated = eventMapper.decreaseAvailableTickets(command.showTimeId());
            if (updated == 0) {
                throw new IllegalStateException("No hay cupos disponibles para entrada general.");
            }

            // Insertar reserva sin asiento
            res = Reservation.builder()
                    .id(UUID.randomUUID())
                    .showTimeId(command.showTimeId())
                    .ticketTypeId(command.ticketTypeId())
                    .userId(command.userId())
                    .status("LOCKED")
                    .expiresAt(LocalDateTime.now().plusMinutes(10))
                    .build();
            reservationMapper.insert(res);
        }*/
        UUID reservationId = reservationApi.lockSeat(
                command.showTimeId(),
                command.seatId(),
                command.ticketTypeId(),
                command.userId()
        );
        // 2. Crear la cabecera del Booking (Aggregate Root)
        UUID bookingId = UUID.randomUUID();
       // assert res != null;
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
