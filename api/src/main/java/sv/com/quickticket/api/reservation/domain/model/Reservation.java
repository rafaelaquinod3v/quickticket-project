package sv.com.quickticket.api.reservation.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AggregateRoot
public class Reservation {
    @EqualsAndHashCode.Include
    private UUID id;

    private UUID showTimeId;
    private UUID seatId;      // Puede ser null si es entrada general sin asiento
    private UUID ticketTypeId;
    private UUID userId;

    private String status;    // 'LOCKED', 'RELEASED', 'CONFIRMED'
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;

    // Método de negocio (Domain Logic)
    public boolean isExpired() {
        return LocalDateTime.now().isAfter(this.expiresAt);
    }
}
