package sv.com.quickticket.api.booking.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record BookingDTO(
    UUID id,
    UUID userId,
    BigDecimal totalAmount,
    String currency,
    String status,
    LocalDateTime expirationTimer,
    List<BookingItemDTO> items
) {}
