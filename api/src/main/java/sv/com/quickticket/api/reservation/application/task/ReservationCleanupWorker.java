package sv.com.quickticket.api.reservation.application.task;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.reservation.domain.events.ReservationExpiredEvent;
import sv.com.quickticket.api.reservation.infrastructure.persistance.mapper.ReservationMapper;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReservationCleanupWorker {

    private final ReservationMapper reservationMapper;
    private final ApplicationEventPublisher eventPublisher;

    // Se ejecuta cada 1 minuto (60000 ms)
    @Scheduled(fixedRate = 60000)
    @Transactional
    public void cleanup() {
        int releasedCount = reservationMapper.releaseExpiredReservations();
        if (releasedCount > 0) {
            log.info("Limpieza de inventario: Se han liberado {} asientos expirados.", releasedCount);
            eventPublisher.publishEvent(new ReservationExpiredEvent());
        }
    }
}
