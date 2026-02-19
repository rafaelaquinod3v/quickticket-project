package sv.com.quickticket.api.booking.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.Entity;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor  // Obligatorio para MyBatis (instanciación por reflexión)
@AllArgsConstructor // Obligatorio para el @Builder
@ToString(exclude = "bookingId") // Evita recursividad si el log imprime el padre
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // Identidad basada solo en el ID
@Entity
public class BookingItem {
    @EqualsAndHashCode.Include
    private UUID id;
    private UUID bookingId;
    private UUID reservationId; // El "producto" en este dominio
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
}
