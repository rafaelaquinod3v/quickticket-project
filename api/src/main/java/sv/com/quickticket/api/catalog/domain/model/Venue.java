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
@ToString(exclude = "seats")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AggregateRoot
public class Venue {
    @EqualsAndHashCode.Include
    private UUID id;
    private String name;
    private String address;
    private Integer totalCapacity;
    private LocalDateTime createdAt;

    // Relación: Un recinto tiene muchos asientos fijos
    private List<Seat> seats;
}
