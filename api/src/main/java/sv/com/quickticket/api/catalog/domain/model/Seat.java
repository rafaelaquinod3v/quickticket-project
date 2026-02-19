package sv.com.quickticket.api.catalog.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.Entity;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Seat {
    private UUID id;
    private UUID venueId;
    private String rowName;   // Ej: 'A', 'B'
    private Integer seatNumber; // Ej: 1, 2, 3
    private boolean isBlocked; // Para mantenimiento o preventas
}
