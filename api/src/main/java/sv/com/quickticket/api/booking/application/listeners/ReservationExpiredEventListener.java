package sv.com.quickticket.api.booking.application.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.booking.infrastructure.persistance.mapper.BookingMapper;
import sv.com.quickticket.api.reservation.domain.events.ReservationExpiredEvent;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReservationExpiredEventListener {

    private final BookingMapper bookingMapper;

    @ApplicationModuleListener
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(ReservationExpiredEvent event) {
        log.info("Recibido evento de expiración de reservas. Sincronizando estados de Bookings...");

        // Ejecuta el SQL que definimos para marcar como EXPIRED
        int updatedCount = bookingMapper.cancelExpiredBookings();

        if (updatedCount > 0) {
            log.info("Sincronización completada: {} bookings marcados como EXPIRED.", updatedCount);
        }
    }
}
