package sv.com.quickticket.api.reservation.infrastructure.persistance.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import sv.com.quickticket.api.reservation.domain.model.Reservation;

import java.util.List;
import java.util.UUID;

@Mapper
public interface ReservationMapper {
    /**
     * Inserta una reserva validando disponibilidad atómica.
     * Retorna 1 si tuvo éxito, 0 si el asiento ya estaba bloqueado.
     */
    int insert(Reservation reservation);

    Reservation findById(@Param("id") UUID id);

    void updateStatus(@Param("id") UUID id, @Param("status") String status);

    /**
     * Cambia el estado de LOCKED a RELEASED para todas las reservas cuya
     * fecha de expiración sea menor a la actual.
     * @return Cantidad de asientos liberados.
     */
    int releaseExpiredReservations();

    /**
     * Busca los IDs de asientos bloqueados para un evento específico.
     */
    List<UUID> findLockedSeatIdsByShowTime(@Param("showTimeId") UUID showTimeId);

    void confirmByBookingId(@Param("bookingId") UUID bookingId);
}
