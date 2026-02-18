package sv.com.quickticket.api.booking;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.event.EventMapper;

import java.util.UUID;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingCommandHandler {

    private final BookingMapper bookingMapper;
    private final ReservationMapper reservationMapper;
    private final EventMapper eventMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public UUID handle(CreateBookingCommand command) {

        // 1. Lógica para Asiento Numerado vs General
        if (command.seatId() != null) {
            // Caso Numerado: El Mapper SQL protege contra duplicados (WHERE NOT EXISTS)
            Reservation res = Reservation.builder()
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
            reservationMapper.insert(Reservation.builder()
                    .id(UUID.randomUUID())
                    .showTimeId(command.showTimeId())
                    .ticketTypeId(command.ticketTypeId())
                    .userId(command.userId())
                    .status("LOCKED")
                    .expiresAt(LocalDateTime.now().plusMinutes(10))
                    .build());
        }

        // 2. Crear la cabecera del Booking (Aggregate Root)
        Booking booking = Booking.builder()
                .id(UUID.randomUUID())
                .userId(command.userId())
                .totalAmount(command.price()) // Aquí podrías re-validar el precio contra la DB
                .currency("USD")
                .status("PENDING_PAYMENT")
                .expirationTimer(LocalDateTime.now().plusMinutes(10))
                .build();

        bookingMapper.insertBooking(booking);

        // 3. Publicar Evento para Modulith
        // Esto se guarda en la tabla de eventos y se dispara tras el commit de la transacción
        eventPublisher.publishEvent(new BookingCreatedEvent(booking.getId(), booking.getUserId()));

        return booking.getId();
    }
}
