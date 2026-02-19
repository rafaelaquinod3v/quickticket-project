package sv.com.quickticket.api.sales.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter // O @Data si prefieres acceso total
@NoArgsConstructor // OBLIGATORIO: MyBatis necesita un constructor vacío para instanciar el objeto
@AllArgsConstructor // Útil para crear el objeto rápidamente en el Service
@Builder // Excelente para el patrón de creación en DDD
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // Compara Bookings solo por su ID
@AggregateRoot
public class Order {
    @EqualsAndHashCode.Include
    private UUID id;
    private UUID bookingId;
    private UUID userId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private BigDecimal taxAmount;
    private String status; // COMPLETED, REFUNDED, CANCELLED

}
