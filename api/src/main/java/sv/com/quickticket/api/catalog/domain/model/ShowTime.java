package sv.com.quickticket.api.catalog.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.Entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ShowTime {
    private UUID id;
    private UUID eventId;
    private UUID venueId;
    private LocalDateTime startTime;
    private Integer availableTickets;

    // Relación: Cada horario tiene sus propios precios/tipos de ticket
    private List<TicketType> ticketTypes;
}
