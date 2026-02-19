package sv.com.quickticket.api.reservation.application.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.reservation.api.ReservationApi;
import sv.com.quickticket.api.reservation.api.ReservationRequest;
import sv.com.quickticket.api.reservation.domain.model.Reservation;
import sv.com.quickticket.api.reservation.infrastructure.persistance.mapper.ReservationMapper;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReservationService implements ReservationApi {

    private final ReservationMapper reservationMapper;

    @Transactional
    public UUID lockSeat(ReservationRequest reservationRequest) {
        Reservation res = Reservation.builder()
                .id(UUID.randomUUID())
                .showTimeId(reservationRequest.showTimeId())
                .seatId(reservationRequest.seatId())
                .ticketTypeId(reservationRequest.ticketTypeId())
                .userId(reservationRequest.userId())
                .status("LOCKED")
                .expiresAt(LocalDateTime.now().plusMinutes(10))
                .build();

        int inserted = reservationMapper.insert(res);
        if (inserted == 0) {
            throw new IllegalStateException("Asiento no disponible.");
        }
        return res.getId();
    }

    @Override
    public void confirmReservationsByBookingId(UUID bookingId) {
        reservationMapper.confirmByBookingId(bookingId);
    }
}
