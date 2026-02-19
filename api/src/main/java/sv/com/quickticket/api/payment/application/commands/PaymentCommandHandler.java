package sv.com.quickticket.api.payment.application.commands;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.booking.api.BookingApi;
import sv.com.quickticket.api.booking.api.BookingDTO;
import sv.com.quickticket.api.payment.domain.events.PaymentConfirmedEvent;
import sv.com.quickticket.api.reservation.api.ReservationApi;

@Service
@RequiredArgsConstructor
public class PaymentCommandHandler {

    private final BookingApi bookingApi;
    private final ReservationApi reservationApi;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public void handle(ConfirmPaymentCommand command) {
        // 1. Recuperar el Booking
        BookingDTO bookingDTO = bookingApi.findByIdWithoutItems(command.bookingId());
        if (bookingDTO == null || !"PENDING_PAYMENT".equals(bookingDTO.status())) {
            throw new IllegalStateException("El pago no puede procesarse: Booking no encontrado o ya expirado/pagado.");
        }

        // 2. CAMBIO DE ESTADO: Confirmar Reservas (Paso crítico)
        // Esto evita que el CleanupWorker las libere, ya que el status dejará de ser 'LOCKED'
        reservationApi.confirmReservationsByBookingId(bookingDTO.id());

        // 3. CAMBIO DE ESTADO: Marcar Booking como pagado
        bookingApi.markAsPaid(bookingDTO.id());

        // 4. Notificar al sistema para generar Tickets y Órdenes
        eventPublisher.publishEvent(new PaymentConfirmedEvent(bookingDTO.id(), bookingDTO.userId()));
    }
}
