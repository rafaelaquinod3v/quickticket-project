package sv.com.quickticket.api.booking.domain.events;

import java.util.UUID;

/**
 * Evento de dominio para notificar que un Booking ha sido creado.
 * Spring Modulith lo persistirá en la tabla event_publication.
 */
public record BookingCreatedEvent(UUID bookingId, UUID userId) {
}
