package sv.com.quickticket.api.booking.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter // O @Data si prefieres acceso total
@NoArgsConstructor // OBLIGATORIO: MyBatis necesita un constructor vacío para instanciar el objeto
@AllArgsConstructor // Útil para crear el objeto rápidamente en el Service
@Builder // Excelente para el patrón de creación en DDD
@ToString(exclude = "items") // Evita que al imprimir un Booking se impriman mil items
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // Compara Bookings solo por su ID
@AggregateRoot
public class Booking {
    @EqualsAndHashCode.Include
    private UUID id;
    private UUID userId;
    private BigDecimal totalAmount;
    private String currency;
    private String status;
    private LocalDateTime expirationTimer;
    private LocalDateTime createdAt;

    private List<BookingItem> items;

    public BigDecimal getTotalAmount() {
        if (items == null || items.isEmpty()) return BigDecimal.ZERO;
        return items.stream()
                .map(BookingItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
