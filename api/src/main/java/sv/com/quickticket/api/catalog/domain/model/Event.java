package sv.com.quickticket.api.catalog.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "showTimes")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AggregateRoot
public class Event {
    @EqualsAndHashCode.Include
    private UUID id;
    private String name;
    private String description;
    private String category;
    private Boolean active;
    private LocalDateTime createdAt;

    // Relación: Un Evento tiene varias funciones/horarios
    private List<ShowTime> showTimes;
}
