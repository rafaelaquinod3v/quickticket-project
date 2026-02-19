package sv.com.quickticket.api.booking.api;

import java.math.BigDecimal;
import java.util.UUID;

public record BookingItemDTO(
    UUID id,
    UUID bookingId,
    UUID reservationId, // El "producto" en este dominio
    BigDecimal unitPrice,
    BigDecimal subtotal
) {}
