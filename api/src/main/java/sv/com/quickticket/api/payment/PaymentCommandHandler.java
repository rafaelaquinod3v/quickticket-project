package sv.com.quickticket.api.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.booking.domain.model.Booking;
import sv.com.quickticket.api.booking.infrastructure.persistance.mapper.BookingMapper;
import sv.com.quickticket.api.reservation.infrastructure.persistance.mapper.ReservationMapper;

@Service
@RequiredArgsConstructor
public class PaymentCommandHandler {

    private final BookingMapper bookingMapper;
    private final ReservationMapper reservationMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public void handle(ConfirmPaymentCommand command) {
        // 1. Recuperar el Booking
        Booking booking = bookingMapper.findById(command.bookingId());

        if (booking == null || !"PENDING_PAYMENT".equals(booking.getStatus())) {
            throw new IllegalStateException("El pago no puede procesarse: Booking no encontrado o ya expirado/pagado.");
        }

        // 2. CAMBIO DE ESTADO: Confirmar Reservas (Paso crítico)
        // Esto evita que el CleanupWorker las libere, ya que el status dejará de ser 'LOCKED'
        reservationMapper.confirmByBookingId(booking.getId());

        // 3. CAMBIO DE ESTADO: Marcar Booking como pagado
        bookingMapper.updateStatus(booking.getId(), "PAID");

        // 4. Notificar al sistema para generar Tickets y Órdenes
        eventPublisher.publishEvent(new PaymentConfirmedEvent(booking.getId(), booking.getUserId()));
    }
}
